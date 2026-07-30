package com.nomakey.authenticator.watchsync

import android.content.Context
import com.google.android.gms.wearable.PutDataMapRequest
import com.google.android.gms.wearable.Wearable
import com.nomakey.authenticator.core.crypto.SecretEncryption
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.sync.SyncConstants
import org.json.JSONArray
import org.json.JSONObject

/**
 * One-time encrypted sync to Wear OS via Data Layer API.
 */
class WatchSyncManager(
    private val context: Context,
    private val secretEncryption: SecretEncryption
) {
    private val dataClient by lazy { Wearable.getDataClient(context) }

    fun sendAccount(account: Account): Result<Unit> = runCatching {
        sendAccounts(listOf(account))
    }

    fun sendAllAccounts(): Result<Unit> = runCatching {
        sendAccounts(secretEncryption.getAllAccounts())
    }

    private fun sendAccounts(accounts: List<Account>) {
        val payload = buildPayload(accounts)
        val request = PutDataMapRequest.create(SyncConstants.SYNC_PATH).apply {
            dataMap.putString("payload", payload)
            dataMap.putLong("timestamp", System.currentTimeMillis())
        }.asPutDataRequest().setUrgent()

        dataClient.putDataItem(request)
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putLong(KEY_LAST_SYNC, System.currentTimeMillis())
            .putInt(KEY_LAST_COUNT, accounts.size)
            .apply()
    }

    fun getLastSyncMessage(): String {
        val prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val lastSync = prefs.getLong(KEY_LAST_SYNC, 0L)
        val count = prefs.getInt(KEY_LAST_COUNT, 0)
        return if (lastSync == 0L) {
            "No watch sync performed yet"
        } else {
            "Last sync: $count account(s) at ${java.text.DateFormat.getDateTimeInstance().format(lastSync)}"
        }
    }

    private fun buildPayload(accounts: List<Account>): String {
        val root = JSONObject().apply {
            put("schemaVersion", SecretEncryption.CURRENT_SCHEMA_VERSION)
            put("accounts", JSONArray().apply {
                accounts.forEach { account ->
                    put(JSONObject().apply {
                        put("id", account.id)
                        put("issuer", account.issuer)
                        put("accountName", account.accountName)
                        put("secret", account.secret)
                        put("otpType", account.otpType.name)
                        put("digits", account.digits)
                        put("period", account.period)
                        put("counter", account.counter)
                        put("algorithm", account.algorithm.name)
                    })
                }
            })
        }
        return root.toString()
    }

    companion object {
        private const val PREFS = "watch_sync_prefs"
        private const val KEY_LAST_SYNC = "last_sync"
        private const val KEY_LAST_COUNT = "last_count"
    }
}
