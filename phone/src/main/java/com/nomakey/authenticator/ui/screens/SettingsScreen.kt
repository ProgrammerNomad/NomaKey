package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nomakey.authenticator.BuildConfig
import com.nomakey.authenticator.security.RootDetector
import com.nomakey.authenticator.ui.viewmodel.SettingsUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    uiState: SettingsUiState,
    onBack: () -> Unit,
    onAppLockEnabledChange: (Boolean) -> Unit,
    onAutoLockTimeoutChange: (Int) -> Unit,
    onScreenshotBlockChange: (Boolean) -> Unit,
    onExportBackup: (String) -> Unit,
    onImportBackup: (String, String) -> Unit
) {
    var exportPassword by remember { mutableStateOf("") }
    var importPassword by remember { mutableStateOf("") }
    var importPayload by remember { mutableStateOf("") }
    val rootWarning = RootDetector.getWarningMessage(androidx.compose.ui.platform.LocalContext.current)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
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
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            rootWarning?.let {
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)) {
                    Text(it, modifier = Modifier.padding(12.dp))
                }
            }

            Text("Security", style = MaterialTheme.typography.titleMedium)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("App lock")
                Switch(checked = uiState.appLockEnabled, onCheckedChange = onAppLockEnabledChange)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Block screenshots")
                Switch(checked = uiState.screenshotBlockEnabled, onCheckedChange = onScreenshotBlockChange)
            }
            Text("Auto-lock timeout: ${uiState.autoLockTimeoutMinutes} min")
            Slider(
                value = uiState.autoLockTimeoutMinutes.toFloat(),
                onValueChange = { onAutoLockTimeoutChange(it.toInt()) },
                valueRange = 1f..30f,
                steps = 28
            )

            Divider()

            Text("Backup", style = MaterialTheme.typography.titleMedium)
            Text(uiState.backupMessage)
            Text(uiState.lastSyncMessage, style = MaterialTheme.typography.bodySmall)

            Text("Encrypted export (manual backup)", style = MaterialTheme.typography.titleSmall)
            OutlinedTextField(
                value = exportPassword,
                onValueChange = { exportPassword = it },
                label = { Text("Export password") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = { onExportBackup(exportPassword) },
                enabled = exportPassword.length >= 8,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Export")
            }
            uiState.exportMessage?.let { Text(it, style = MaterialTheme.typography.bodySmall) }

            Text("Encrypted import", style = MaterialTheme.typography.titleSmall)
            OutlinedTextField(
                value = importPassword,
                onValueChange = { importPassword = it },
                label = { Text("Import password") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = importPayload,
                onValueChange = { importPayload = it },
                label = { Text("Backup JSON") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 4
            )
            Button(
                onClick = { onImportBackup(importPassword, importPayload) },
                enabled = importPassword.isNotEmpty() && importPayload.isNotEmpty(),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Import")
            }
            uiState.importMessage?.let { Text(it, style = MaterialTheme.typography.bodySmall) }

            Divider()

            Text("About", style = MaterialTheme.typography.titleMedium)
            Text("NomaKey Authenticator v${BuildConfig.VERSION_NAME}")
            Text("Offline-first 2FA for Android & Wear OS")
        }
    }
}
