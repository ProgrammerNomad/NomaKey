package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalView
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.qr.QrScanner
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.components.NomaTextButton
import com.nomakey.authenticator.ui.theme.NomaSpacing
import com.nomakey.authenticator.util.NomaHaptics

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddAccountScreen(
    isSaving: Boolean,
    errorMessage: String?,
    onBack: () -> Unit,
    onQrScanned: (String) -> Unit,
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
    ) -> Unit,
    onAccountSaved: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Scan QR", "Manual")

    var issuer by remember { mutableStateOf("") }
    var accountName by remember { mutableStateOf("") }
    var secret by remember { mutableStateOf("") }
    var otpType by remember { mutableStateOf(OtpType.TOTP) }
    var digits by remember { mutableIntStateOf(6) }
    var period by remember { mutableIntStateOf(30) }
    var algorithm by remember { mutableStateOf(Algorithm.SHA1) }
    var group by remember { mutableStateOf("") }
    var tags by remember { mutableStateOf("") }
    val view = LocalView.current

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
                    modifier = Modifier.padding(NomaSpacing.md)
                )
            }

            when (selectedTab) {
                0 -> {
                    Column(modifier = Modifier.fillMaxSize()) {
                        QrScanner(
                            modifier = Modifier
                                .fillMaxWidth()
                                .weight(1f),
                            onQrScanned = { uri ->
                                NomaHaptics.confirm(view)
                                onQrScanned(uri)
                            }
                        )
                        NomaTextButton(
                            text = "Can't scan? Enter manually",
                            onClick = { selectedTab = 1 },
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(NomaSpacing.md)
                        )
                    }
                }
                1 -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(NomaSpacing.md),
                        verticalArrangement = Arrangement.spacedBy(NomaSpacing.sm)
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

                        Row(horizontalArrangement = Arrangement.spacedBy(NomaSpacing.sm)) {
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

                        NomaPrimaryButton(
                            text = if (isSaving) "Saving..." else "Save Account",
                            onClick = {
                                onSaveManual(
                                    issuer, accountName, secret, otpType,
                                    digits, period, algorithm, group, tags, onAccountSaved
                                )
                            },
                            enabled = !isSaving && secret.isNotBlank(),
                            loading = isSaving,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}
