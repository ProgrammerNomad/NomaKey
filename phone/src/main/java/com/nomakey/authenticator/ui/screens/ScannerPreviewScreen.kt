package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.ui.components.*
import com.nomakey.authenticator.ui.theme.NomaSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScannerPreviewScreen(
    pendingAccount: Account?,
    duplicateAccount: Account?,
    isSaving: Boolean,
    errorMessage: String?,
    onBack: () -> Unit,
    onCancel: () -> Unit,
    onSave: (replaceDuplicate: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Confirm account") },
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
                .padding(NomaSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NomaSpacing.md)
        ) {
            errorMessage?.let {
                Text(it, color = MaterialTheme.colorScheme.error)
            }

            pendingAccount?.let { account ->
                NomaCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        NomaAccountAvatar(account = account)
                        Spacer(Modifier.width(NomaSpacing.sm))
                        Column {
                            Text(
                                text = account.issuer.ifBlank { account.accountName },
                                style = MaterialTheme.typography.titleMedium
                            )
                            if (account.accountName.isNotBlank() && account.issuer.isNotBlank()) {
                                Text(
                                    text = account.accountName,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Text(
                                text = buildString {
                                    append(if (account.otpType == OtpType.TOTP) "TOTP" else "HOTP")
                                    append(" · ${account.digits} digits")
                                    if (account.otpType == OtpType.TOTP) append(" · ${account.period}s")
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                duplicateAccount?.let {
                    NomaSecurityBanner(
                        message = "Similar account exists: ${it.issuer.ifBlank { it.accountName }}",
                        actionLabel = "Replace",
                        onAction = { onSave(true) },
                        onDismiss = { },
                        severity = BannerSeverity.Warning
                    )
                }
            } ?: Text("No account to preview", style = MaterialTheme.typography.bodyLarge)

            Spacer(Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(NomaSpacing.sm)
            ) {
                NomaOutlinedButton(
                    text = "Cancel",
                    onClick = onCancel,
                    modifier = Modifier.weight(1f)
                )
                NomaPrimaryButton(
                    text = "Save account",
                    onClick = { onSave(false) },
                    enabled = pendingAccount != null,
                    loading = isSaving,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}
