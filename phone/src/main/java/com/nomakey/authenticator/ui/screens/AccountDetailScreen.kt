package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.ui.components.NomaDangerButton
import com.nomakey.authenticator.ui.components.NomaOTPCard
import com.nomakey.authenticator.ui.components.NomaOutlinedButton
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.theme.NomaSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AccountDetailScreen(
    account: Account,
    onBack: () -> Unit,
    onDelete: () -> Unit,
    onIncrementHotp: () -> Unit,
    onSendToWatch: () -> Unit
) {
    var showDeleteDialog by remember { mutableStateOf(false) }
    var syncMessage by remember { mutableStateOf<String?>(null) }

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
                .padding(NomaSpacing.lg),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(NomaSpacing.md)
        ) {
            NomaOTPCard(
                account = account,
                onCopy = { /* copied inside card */ },
                onClick = { }
            )

            Row(horizontalArrangement = Arrangement.spacedBy(NomaSpacing.sm)) {
                NomaPrimaryButton(
                    text = "Send to Watch",
                    onClick = {
                        onSendToWatch()
                        syncMessage = "Sent to watch"
                    }
                )
                if (account.otpType == OtpType.HOTP) {
                    NomaOutlinedButton(text = "Next HOTP", onClick = onIncrementHotp)
                }
            }

            syncMessage?.let { Text(it, style = MaterialTheme.typography.bodySmall) }

            Text(
                text = "Algorithm: ${account.algorithm} · ${account.digits} digits · ${account.period}s",
                style = MaterialTheme.typography.bodyMedium
            )
            account.group?.let { Text("Group: $it", style = MaterialTheme.typography.bodyMedium) }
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
                NomaDangerButton(
                    text = "Delete",
                    onClick = {
                        showDeleteDialog = false
                        onDelete()
                    }
                )
            },
            dismissButton = {
                NomaOutlinedButton(text = "Cancel", onClick = { showDeleteDialog = false })
            }
        )
    }
}
