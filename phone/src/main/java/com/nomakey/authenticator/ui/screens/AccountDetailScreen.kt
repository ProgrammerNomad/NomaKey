package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Watch
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.core.otp.Base32
import com.nomakey.authenticator.core.otp.HotpGenerator
import com.nomakey.authenticator.core.otp.TotpGenerator
import com.nomakey.authenticator.security.ClipboardHelper
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountDetailScreen(
    account: Account,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onIncrementHotp: () -> Unit,
    onSendToWatch: () -> Unit
) {
    val context = LocalContext.current
    var currentCode by remember(account.id) { mutableStateOf("------") }
    var remainingSeconds by remember(account.id) { mutableStateOf(account.period) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    var syncMessage by remember { mutableStateOf<String?>(null) }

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
                    remainingSeconds = TotpGenerator.getRemainingSeconds(period = account.period)
                    delay(1_000)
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(account.issuer.ifBlank { account.accountName }) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = account.accountName,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = currentCode.chunked(3).joinToString(" "),
                style = MaterialTheme.typography.displayLarge,
                fontWeight = FontWeight.Bold
            )

            if (account.otpType == OtpType.TOTP) {
                Text("Refreshes in ${remainingSeconds}s")
            }

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { ClipboardHelper.copyOtp(context, currentCode) }) {
                    Icon(Icons.Default.ContentCopy, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Copy")
                }

                OutlinedButton(onClick = {
                    onSendToWatch()
                    syncMessage = "Sent to watch"
                }) {
                    Icon(Icons.Default.Watch, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Send to Watch")
                }
            }

            if (account.otpType == OtpType.HOTP) {
                Button(onClick = onIncrementHotp) {
                    Text("Generate Next Code")
                }
            }

            syncMessage?.let { Text(it, style = MaterialTheme.typography.bodySmall) }

            account.group?.let {
                Text("Group: $it", style = MaterialTheme.typography.bodyMedium)
            }
            if (account.tags.isNotEmpty()) {
                Text("Tags: ${account.tags.joinToString(", ")}", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }

    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete account?") },
            confirmButton = {
                TextButton(onClick = {
                    showDeleteDialog = false
                    onDelete()
                }) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
            }
        )
    }
}
