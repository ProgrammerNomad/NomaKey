package com.nomakey.authenticator

import android.app.Application
import com.nomakey.authenticator.core.crypto.KeystoreManager
import com.nomakey.authenticator.core.crypto.SecretEncryption
import com.nomakey.authenticator.core.data.AccountRepository
import com.nomakey.authenticator.backup.BackupManager
import com.nomakey.authenticator.security.AppLockManager
import com.nomakey.authenticator.watchsync.WatchSyncManager

class NomaKeyApplication : Application() {

    lateinit var accountRepository: AccountRepository
        private set

    lateinit var appLockManager: AppLockManager
        private set

    lateinit var backupManager: BackupManager
        private set

    lateinit var watchSyncManager: WatchSyncManager
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this

        val keystoreManager = KeystoreManager(this)
        val secretEncryption = SecretEncryption(keystoreManager)
        accountRepository = AccountRepository(secretEncryption)
        appLockManager = AppLockManager(this, keystoreManager)
        backupManager = BackupManager(this, secretEncryption)
        watchSyncManager = WatchSyncManager(this, secretEncryption)
    }

    companion object {
        lateinit var instance: NomaKeyApplication
            private set
    }
}
