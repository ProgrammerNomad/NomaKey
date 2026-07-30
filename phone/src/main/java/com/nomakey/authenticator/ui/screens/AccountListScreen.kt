package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.DismissDirection
import androidx.compose.material.DismissValue
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.SwipeToDismiss
import androidx.compose.material.rememberDismissState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.core.otp.Base32
import com.nomakey.authenticator.core.otp.HotpGenerator
import com.nomakey.authenticator.core.otp.TotpGenerator
import com.nomakey.authenticator.security.ClipboardHelper
import com.nomakey.authenticator.ui.components.*
import com.nomakey.authenticator.ui.theme.NomaKeyTheme
import com.nomakey.authenticator.ui.theme.NomaSpacing
import com.nomakey.authenticator.util.TimeDriftChecker
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun AccountListScreen(
    accounts: List<Account>,
    searchQuery: String,
    isLoading: Boolean,
    errorMessage: String?,
    onSearchQueryChange: (String) -> Unit,
    onAddAccountClick: () -> Unit,
    onAccountClick: (Account) -> Unit,
    onDeleteAccount: (String) -> Unit,
    onUndoDelete: () -> Unit,
    onClearUndo: () -> Unit,
    onSettingsClick: () -> Unit,
    onDismissError: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    var driftDismissed by remember { mutableStateOf(false) }
    val driftWarning = remember { TimeDriftChecker.getDriftWarning(null) }
    val pendingDeleteId = remember { mutableStateOf<String?>(null) }

    Scaffold(
        modifier = modifier,
        snackbarHost = { NomaSnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("NomaKey") },
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddAccountClick,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Account")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            NomaSearchBar(
                query = searchQuery,
                onQueryChange = onSearchQueryChange,
                modifier = Modifier.padding(horizontal = NomaSpacing.md, vertical = NomaSpacing.sm)
            )

            if (!driftDismissed && driftWarning != null) {
                NomaSecurityBanner(
                    message = driftWarning,
                    actionLabel = "Settings",
                    onAction = onSettingsClick,
                    onDismiss = { driftDismissed = true },
                    severity = BannerSeverity.Warning,
                    modifier = Modifier.padding(horizontal = NomaSpacing.md, vertical = NomaSpacing.xs)
                )
            }

            errorMessage?.let { message ->
                NomaSecurityBanner(
                    message = message,
                    actionLabel = "Dismiss",
                    onAction = onDismissError,
                    onDismiss = onDismissError,
                    severity = BannerSeverity.Error,
                    modifier = Modifier.padding(horizontal = NomaSpacing.md, vertical = NomaSpacing.xs)
                )
            }

            when {
                isLoading -> {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator()
                    }
                }
                accounts.isEmpty() -> {
                    NomaEmptyState(
                        title = "No Accounts Yet",
                        description = "Tap the + button to add your first authenticator account"
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(NomaSpacing.md),
                        verticalArrangement = Arrangement.spacedBy(NomaSpacing.sm)
                    ) {
                        items(accounts, key = { it.id }) { account ->
                            val swipeDismissState = rememberDismissState(
                                confirmStateChange = { value ->
                                    if (value == DismissValue.DismissedToStart) {
                                        pendingDeleteId.value = account.id
                                        true
                                    } else {
                                        false
                                    }
                                }
                            )
                            SwipeToDismiss(
                                state = swipeDismissState,
                                directions = setOf(DismissDirection.EndToStart),
                                background = {
                                    Box(
                                        Modifier
                                            .fillMaxSize()
                                            .padding(horizontal = NomaSpacing.md),
                                        contentAlignment = Alignment.CenterEnd
                                    ) {
                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Delete",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                },
                                dismissContent = {
                                    AccountOtpItem(
                                        account = account,
                                        onCopy = { code ->
                                            ClipboardHelper.copyOtp(context, code)
                                        },
                                        onClick = { onAccountClick(account) }
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    pendingDeleteId.value?.let { accountId ->
        AlertDialog(
            onDismissRequest = { pendingDeleteId.value = null },
            title = { Text("Delete account?") },
            text = { Text("You can undo this within 5 seconds.") },
            confirmButton = {
                NomaTextButton(
                    text = "Delete",
                    onClick = {
                        onDeleteAccount(accountId)
                        pendingDeleteId.value = null
                        scope.launch {
                            val result = snackbarHostState.showSnackbar(
                                message = "Account deleted",
                                actionLabel = "Undo",
                                duration = SnackbarDuration.Long
                            )
                            when (result) {
                                SnackbarResult.ActionPerformed -> onUndoDelete()
                                SnackbarResult.Dismissed -> onClearUndo()
                            }
                        }
                    }
                )
            },
            dismissButton = {
                NomaTextButton(text = "Cancel", onClick = { pendingDeleteId.value = null })
            }
        )
    }
}

@Composable
private fun AccountOtpItem(
    account: Account,
    onCopy: (String) -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    var currentCode by remember(account.id) { mutableStateOf("------") }

    LaunchedEffect(account.id, account.otpType, account.period, account.counter) {
        while (true) {
            try {
                val secret = Base32.decode(account.secret)
                if (account.otpType == OtpType.TOTP) {
                    currentCode = TotpGenerator.generate(
                        secret = secret,
                        period = account.period,
                        digits = account.digits,
                        algorithm = account.algorithm.getHmacAlgorithm()
                    )
                    kotlinx.coroutines.delay(1_000)
                } else {
                    currentCode = HotpGenerator.generate(
                        secret = secret,
                        counter = account.counter,
                        digits = account.digits,
                        algorithm = account.algorithm.getHmacAlgorithm()
                    )
                    break
                }
            } catch (_: Exception) {
                currentCode = "ERROR"
                break
            }
        }
    }

    NomaOTPCard(
        account = account,
        onCopy = { onCopy(currentCode) },
        onClick = onClick,
        modifier = modifier.fillMaxWidth()
    )
}

@Preview(showBackground = true)
@Composable
fun AccountListScreenPreview() {
    NomaKeyTheme {
        AccountListScreen(
            accounts = listOf(
                Account(
                    id = "1",
                    issuer = "GitHub",
                    accountName = "user@example.com",
                    secret = "JBSWY3DPEHPK3PXP",
                    otpType = OtpType.TOTP,
                    algorithm = Algorithm.SHA1
                )
            ),
            searchQuery = "",
            isLoading = false,
            errorMessage = null,
            onSearchQueryChange = {},
            onAddAccountClick = {},
            onAccountClick = {},
            onDeleteAccount = {},
            onUndoDelete = {},
            onClearUndo = {},
            onSettingsClick = {},
            onDismissError = {}
        )
    }
}
