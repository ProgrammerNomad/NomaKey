package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nomakey.authenticator.NomaKeyApplication
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.import.AuthenticatorImportParser
import com.nomakey.authenticator.qr.QrScanner
import com.nomakey.authenticator.ui.viewmodel.AddAccountViewModel
import com.nomakey.authenticator.ui.viewmodel.ViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddAccountScreen(
    onBack: () -> Unit,
    onAccountSaved: () -> Unit,
    onSaveFromQr: (String, () -> Unit) -> Unit,
    onSaveManual: (
        issuer: String,
        accountName: String,
        secret: String,
        otpType: OtpType,
        digits: Int,
        period: Int,
        algorithm: Algorithm,
        group: String?,
        tags: String,
        onSuccess: () -> Unit
    ) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Scan QR", "Manual", "Import")

    var issuer by remember { mutableStateOf("") }
    var accountName by remember { mutableStateOf("") }
    var secret by remember { mutableStateOf("") }
    var otpType by remember { mutableStateOf(OtpType.TOTP) }
    var digits by remember { mutableIntStateOf(6) }
    var period by remember { mutableIntStateOf(30) }
    var algorithm by remember { mutableStateOf(Algorithm.SHA1) }
    var group by remember { mutableStateOf("") }
    var tags by remember { mutableStateOf("") }
    var importText by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val viewModel: AddAccountViewModel = viewModel(
        factory = ViewModelFactory(NomaKeyApplication.instance.accountRepository)
    )
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(uiState.errorMessage) {
        errorMessage = uiState.errorMessage
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Add Account") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            TabRow(selectedTabIndex = selectedTab) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = { Text(title) }
                    )
                }
            }

            errorMessage?.let { msg ->
                Text(
                    text = msg,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp)
                )
            }

            when (selectedTab) {
                0 -> {
                    QrScanner(
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f),
                        onQrScanned = { uri ->
                            if (uri.startsWith("otpauth-migration://")) {
                                AuthenticatorImportParser.parseGoogleAuthenticatorMigration(uri)
                                    .onSuccess { accounts ->
                                        accounts.forEach { account ->
                                            NomaKeyApplication.instance.accountRepository
                                                .saveAccount(account)
                                        }
                                        onAccountSaved()
                                    }
                                    .onFailure { error ->
                                        errorMessage = error.message
                                    }
                            } else {
                                onSaveFromQr(uri, onAccountSaved)
                            }
                        }
                    )
                }
                1 -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedTextField(
                            value = issuer,
                            onValueChange = { issuer = it },
                            label = { Text("Issuer") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = accountName,
                            onValueChange = { accountName = it },
                            label = { Text("Account Name") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = secret,
                            onValueChange = { secret = it },
                            label = { Text("Secret Key (Base32)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = group,
                            onValueChange = { group = it },
                            label = { Text("Group (optional)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        OutlinedTextField(
                            value = tags,
                            onValueChange = { tags = it },
                            label = { Text("Tags (comma-separated)") },
                            modifier = Modifier.fillMaxWidth()
                        )

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(
                                selected = otpType == OtpType.TOTP,
                                onClick = { otpType = OtpType.TOTP },
                                label = { Text("TOTP") }
                            )
                            FilterChip(
                                selected = otpType == OtpType.HOTP,
                                onClick = { otpType = OtpType.HOTP },
                                label = { Text("HOTP") }
                            )
                        }

                        Button(
                            onClick = {
                                onSaveManual(
                                    issuer, accountName, secret, otpType,
                                    digits, period, algorithm, group, tags, onAccountSaved
                                )
                            },
                            enabled = !uiState.isSaving,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(if (uiState.isSaving) "Saving..." else "Save Account")
                        }
                    }
                }
                2 -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text("Paste Aegis JSON export or Google migration URI")
                        OutlinedTextField(
                            value = importText,
                            onValueChange = { importText = it },
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            minLines = 8
                        )
                        Button(
                            onClick = {
                                if (importText.startsWith("otpauth-migration://")) {
                                    AuthenticatorImportParser.parseGoogleAuthenticatorMigration(importText)
                                        .onSuccess { accounts ->
                                            accounts.forEach {
                                                NomaKeyApplication.instance.accountRepository.saveAccount(it)
                                            }
                                            onAccountSaved()
                                        }
                                        .onFailure { errorMessage = it.message }
                                } else {
                                    AuthenticatorImportParser.parseAegisJson(importText)
                                        .onSuccess { accounts ->
                                            accounts.forEach {
                                                NomaKeyApplication.instance.accountRepository.saveAccount(it)
                                            }
                                            onAccountSaved()
                                        }
                                        .onFailure { errorMessage = it.message }
                                }
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Import")
                        }
                    }
                }
            }
        }
    }
}
