package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.ui.components.*
import com.nomakey.authenticator.ui.theme.NomaSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImportPreviewScreen(
    pendingImport: List<Account>,
    duplicateIssuers: Set<String>,
    isSaving: Boolean,
    errorMessage: String?,
    onBack: () -> Unit,
    onCancel: () -> Unit,
    onImport: () -> Unit,
    modifier: Modifier = Modifier
) {
    val conflictCount = pendingImport.count { account ->
        duplicateIssuers.contains(accountKey(account))
    }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Import preview") },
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
            errorMessage?.let {
                Text(
                    it,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(NomaSpacing.md)
                )
            }

            Text(
                text = "${pendingImport.size} accounts · $conflictCount conflicts",
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(horizontal = NomaSpacing.md, vertical = NomaSpacing.sm)
            )

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(NomaSpacing.md),
                verticalArrangement = Arrangement.spacedBy(NomaSpacing.sm)
            ) {
                items(pendingImport, key = { it.id }) { account ->
                    val isDuplicate = duplicateIssuers.contains(accountKey(account))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(NomaSpacing.sm)
                    ) {
                        NomaAccountAvatar(account = account, size = NomaSpacing.lg)
                        Column(Modifier.weight(1f)) {
                            Text(
                                text = account.issuer.ifBlank { account.accountName },
                                style = MaterialTheme.typography.bodyLarge
                            )
                            if (account.accountName.isNotBlank() && account.issuer.isNotBlank()) {
                                Text(
                                    text = account.accountName,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                        if (isDuplicate) {
                            NomaBadge(text = "Duplicate", variant = NomaBadgeVariant.Warning)
                        }
                    }
                }
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(NomaSpacing.md),
                horizontalArrangement = Arrangement.spacedBy(NomaSpacing.sm)
            ) {
                NomaOutlinedButton(
                    text = "Cancel",
                    onClick = onCancel,
                    modifier = Modifier.weight(1f)
                )
                NomaPrimaryButton(
                    text = "Import ${pendingImport.size - conflictCount}",
                    onClick = onImport,
                    enabled = pendingImport.isNotEmpty(),
                    loading = isSaving,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

private fun accountKey(account: Account): String =
    "${account.issuer.lowercase()}|${account.accountName.lowercase()}"
