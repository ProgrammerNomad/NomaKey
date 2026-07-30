package com.nomakey.authenticator.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nomakey.authenticator.backup.BackupManager
import com.nomakey.authenticator.core.data.AccountRepository
import com.nomakey.authenticator.security.AppLockManager
import com.nomakey.authenticator.watchsync.WatchSyncManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SettingsUiState(
    val appLockEnabled: Boolean = false,
    val autoLockTimeoutMinutes: Int = 5,
    val screenshotBlockEnabled: Boolean = true,
    val backupAvailable: Boolean = false,
    val backupMessage: String = "",
    val lastSyncMessage: String = "",
    val exportMessage: String? = null,
    val importMessage: String? = null
)

class SettingsViewModel(
    private val accountRepository: AccountRepository,
    private val appLockManager: AppLockManager,
    private val backupManager: BackupManager,
    private val watchSyncManager: WatchSyncManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        _uiState.update {
            it.copy(
                appLockEnabled = appLockManager.isAppLockEnabled(),
                autoLockTimeoutMinutes = appLockManager.getAutoLockTimeoutMinutes(),
                screenshotBlockEnabled = appLockManager.isScreenshotBlockEnabled(),
                backupAvailable = backupManager.isBackupAvailable(),
                backupMessage = backupManager.getBackupStatusMessage(),
                lastSyncMessage = watchSyncManager.getLastSyncMessage()
            )
        }
    }

    fun setAppLockEnabled(enabled: Boolean) {
        appLockManager.setAppLockEnabled(enabled)
        _uiState.update { it.copy(appLockEnabled = enabled) }
    }

    fun setAutoLockTimeoutMinutes(minutes: Int) {
        appLockManager.setAutoLockTimeoutMinutes(minutes)
        _uiState.update { it.copy(autoLockTimeoutMinutes = minutes) }
    }

    fun setScreenshotBlockEnabled(enabled: Boolean) {
        appLockManager.setScreenshotBlockEnabled(enabled)
        _uiState.update { it.copy(screenshotBlockEnabled = enabled) }
    }

    fun exportBackup(password: String) {
        viewModelScope.launch {
            backupManager.exportEncrypted(password)
                .onSuccess { path ->
                    _uiState.update { it.copy(exportMessage = "Exported to $path") }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(exportMessage = error.message) }
                }
        }
    }

    fun syncNow() {
        watchSyncManager.sendAllAccounts()
        refresh()
    }

    fun importBackup(password: String, json: String) {
        viewModelScope.launch {
            backupManager.importEncrypted(password, json)
                .onSuccess { count ->
                    _uiState.update { it.copy(importMessage = "Imported $count accounts") }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(importMessage = error.message) }
                }
        }
    }

    fun getDiagnosticsText(): String {
        val count = accountRepository.getAllAccounts().getOrNull()?.size ?: 0
        return buildString {
            appendLine("NomaKey Diagnostics")
            appendLine("Accounts: $count")
            appendLine("Backup: ${backupManager.getBackupStatusMessage()}")
            appendLine("Watch: ${watchSyncManager.getLastSyncMessage()}")
            appendLine("App lock: ${appLockManager.isAppLockEnabled()}")
        }
    }
}
