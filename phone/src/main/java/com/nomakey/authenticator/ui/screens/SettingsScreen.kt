package com.nomakey.authenticator.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.nomakey.authenticator.security.RootDetector
import com.nomakey.authenticator.ui.components.NomaCard
import com.nomakey.authenticator.ui.theme.NomaSpacing
import com.nomakey.authenticator.ui.viewmodel.SettingsUiState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    uiState: SettingsUiState,
    onBack: () -> Unit,
    onAppLockEnabledChange: (Boolean) -> Unit,
    onAutoLockTimeoutChange: (Int) -> Unit,
    onScreenshotBlockChange: (Boolean) -> Unit,
    onNavigateBackup: () -> Unit,
    onNavigateExport: () -> Unit,
    onNavigateSecurityHealth: () -> Unit,
    onNavigateDevices: () -> Unit,
    onNavigateAbout: () -> Unit,
    onNavigateImport: () -> Unit
) {
    val rootWarning = RootDetector.getWarningMessage(LocalContext.current)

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
                .padding(NomaSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NomaSpacing.md)
        ) {
            rootWarning?.let {
                NomaCard {
                    Text(it, color = MaterialTheme.colorScheme.error)
                }
            }

            Text("Security", style = MaterialTheme.typography.titleMedium)
            SettingsSwitchRow("App lock", uiState.appLockEnabled, onAppLockEnabledChange)
            SettingsSwitchRow("Block screenshots", uiState.screenshotBlockEnabled, onScreenshotBlockChange)
            Text("Auto-lock timeout: ${uiState.autoLockTimeoutMinutes} min")
            Slider(
                value = uiState.autoLockTimeoutMinutes.toFloat(),
                onValueChange = { onAutoLockTimeoutChange(it.toInt()) },
                valueRange = 1f..30f,
                steps = 28
            )

            Divider()

            Text("Data", style = MaterialTheme.typography.titleMedium)
            SettingsNavRow("Backup & restore", uiState.backupMessage, onNavigateBackup)
            SettingsNavRow("Export accounts", "Encrypted backup file", onNavigateExport)
            SettingsNavRow("Import accounts", "From backup or migration", onNavigateImport)

            Divider()

            Text("Health", style = MaterialTheme.typography.titleMedium)
            SettingsNavRow("Security health", "Review your setup", onNavigateSecurityHealth)
            SettingsNavRow("Watch & devices", uiState.lastSyncMessage, onNavigateDevices)

            Divider()

            Text("About", style = MaterialTheme.typography.titleMedium)
            SettingsNavRow("About & diagnostics", "Version and debug info", onNavigateAbout)
        }
    }
}

@Composable
private fun SettingsSwitchRow(
    label: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = NomaSpacing.xs),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}

@Composable
private fun SettingsNavRow(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    ListItem(
        headlineContent = { Text(title) },
        supportingContent = { Text(subtitle, style = MaterialTheme.typography.bodySmall) },
        trailingContent = {
            Icon(Icons.Default.ChevronRight, contentDescription = null)
        },
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    )
}
