package com.nomakey.authenticator.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.nomakey.authenticator.NomaKeyApplication
import com.nomakey.authenticator.security.AppLockManager
import com.nomakey.authenticator.security.RootDetector
import com.nomakey.authenticator.util.TimeDriftChecker
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class SecurityCheck(
    val label: String,
    val passed: Boolean,
    val actionRoute: String? = null
)

data class SecurityHealthUiState(
    val rating: Int = 3,
    val checks: List<SecurityCheck> = emptyList()
)

class SecurityHealthViewModel(
    private val appLockManager: AppLockManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(SecurityHealthUiState())
    val uiState: StateFlow<SecurityHealthUiState> = _uiState.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        val app = NomaKeyApplication.instance
        val context = app.applicationContext
        val backupOk = app.backupManager.isBackupAvailable()
        val lockOk = appLockManager.isAppLockEnabled()
        val timeOk = TimeDriftChecker.getDriftWarning(null) == null
        val rootOk = RootDetector.getWarningMessage(context) == null
        val syncOk = app.watchSyncManager.getLastSyncMessage().startsWith("Last sync")

        val checks = listOf(
            SecurityCheck("App lock enabled", lockOk),
            SecurityCheck("Backup enabled", backupOk),
            SecurityCheck("Time synchronized", timeOk),
            SecurityCheck("No root detected", rootOk),
            SecurityCheck("Watch sync status OK", syncOk)
        )
        val passed = checks.count { it.passed }
        val rating = when {
            passed >= 5 -> 5
            passed >= 4 -> 4
            passed >= 3 -> 3
            passed >= 2 -> 2
            else -> 1
        }
        _uiState.update { it.copy(rating = rating, checks = checks) }
    }
}
