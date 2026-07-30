package com.nomakey.authenticator.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.nomakey.authenticator.backup.BackupManager
import com.nomakey.authenticator.core.data.AccountRepository
import com.nomakey.authenticator.security.AppLockManager
import com.nomakey.authenticator.watchsync.WatchSyncManager

class ViewModelFactory(
    private val accountRepository: AccountRepository,
    private val appLockManager: AppLockManager? = null,
    private val backupManager: BackupManager? = null,
    private val watchSyncManager: WatchSyncManager? = null
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when {
            modelClass.isAssignableFrom(AccountListViewModel::class.java) ->
                AccountListViewModel(accountRepository) as T
            modelClass.isAssignableFrom(AddAccountViewModel::class.java) ->
                AddAccountViewModel(accountRepository) as T
            modelClass.isAssignableFrom(SettingsViewModel::class.java) ->
                SettingsViewModel(
                    accountRepository,
                    requireNotNull(appLockManager),
                    requireNotNull(backupManager),
                    requireNotNull(watchSyncManager)
                ) as T
            modelClass.isAssignableFrom(SecurityHealthViewModel::class.java) ->
                SecurityHealthViewModel(requireNotNull(appLockManager)) as T
            else -> throw IllegalArgumentException("Unknown ViewModel: ${modelClass.name}")
        }
    }
}
