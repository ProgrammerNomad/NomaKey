package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.nomakey.authenticator.ui.components.NomaCard
import com.nomakey.authenticator.ui.components.NomaPrimaryButton
import com.nomakey.authenticator.ui.components.NomaTextButton
import com.nomakey.authenticator.ui.theme.NomaSpacing

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BackupRestoreScreen(
    backupAvailable: Boolean,
    backupMessage: String,
    importMessage: String?,
    onBack: () -> Unit,
    onNavigateExport: () -> Unit,
    onParseMigrationImport: (String) -> Unit,
    onImportBackup: (String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var importPassword by remember { mutableStateOf("") }
    var importPayload by remember { mutableStateOf("") }

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text("Backup & restore") },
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
                .verticalScroll(rememberScrollState())
                .padding(NomaSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NomaSpacing.md)
        ) {
            NomaCard {
                Text("System backup", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = backupMessage,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = if (backupAvailable) {
                        "Google Auto Backup is enabled for app data."
                    } else {
                        "Enable system backup in Android settings for automatic recovery."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            NomaCard {
                Text("Encrypted export", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = "Create a password-protected backup file you can store anywhere.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(NomaSpacing.sm))
                NomaTextButton(text = "Export accounts →", onClick = onNavigateExport)
            }

            NomaCard {
                Text("Migration import", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = "Paste Aegis JSON or a Google Authenticator migration URI.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(NomaSpacing.md))
                var migrationText by remember { mutableStateOf("") }
                OutlinedTextField(
                    value = migrationText,
                    onValueChange = { migrationText = it },
                    label = { Text("Import data") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4
                )
                Spacer(Modifier.height(NomaSpacing.sm))
                NomaPrimaryButton(
                    text = "Preview import",
                    onClick = { onParseMigrationImport(migrationText) },
                    enabled = migrationText.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            NomaCard {
                Text("Restore from backup", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(NomaSpacing.sm))
                Text(
                    text = "Paste encrypted backup JSON and enter the export password.",
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(Modifier.height(NomaSpacing.md))
                OutlinedTextField(
                    value = importPassword,
                    onValueChange = { importPassword = it },
                    label = { Text("Import password") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )
                OutlinedTextField(
                    value = importPayload,
                    onValueChange = { importPayload = it },
                    label = { Text("Backup JSON") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 4
                )
                importMessage?.let {
                    Text(it, style = MaterialTheme.typography.bodySmall)
                }
                Spacer(Modifier.height(NomaSpacing.sm))
                NomaPrimaryButton(
                    text = "Import",
                    onClick = { onImportBackup(importPassword, importPayload) },
                    enabled = importPassword.isNotEmpty() && importPayload.isNotEmpty(),
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
