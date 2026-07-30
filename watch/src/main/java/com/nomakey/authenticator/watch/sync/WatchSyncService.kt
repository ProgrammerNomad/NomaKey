package com.nomakey.authenticator.watch.sync

import com.google.android.gms.wearable.DataEvent
import com.google.android.gms.wearable.DataEventBuffer
import com.google.android.gms.wearable.DataMapItem
import com.google.android.gms.wearable.WearableListenerService
import com.nomakey.authenticator.core.crypto.KeystoreManager
import com.nomakey.authenticator.core.crypto.SecretEncryption
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.core.sync.SyncConstants
import org.json.JSONArray
import org.json.JSONObject

/**
 * Receives one-time account sync from the phone.
 */
class WatchSyncService : WearableListenerService() {

    override fun onDataChanged(dataEvents: DataEventBuffer) {
        val secretEncryption = SecretEncryption(KeystoreManager(this))
        dataEvents.forEach { event ->
            if (event.type == DataEvent.TYPE_CHANGED &&
                event.dataItem.uri.path == SyncConstants.SYNC_PATH
            ) {
                val dataMap = DataMapItem.fromDataItem(event.dataItem).dataMap
                val payload = dataMap.getString("payload") ?: return@forEach
                parseAndSave(payload, secretEncryption)
            }
        }
    }

    private fun parseAndSave(payload: String, secretEncryption: SecretEncryption) {
        val root = JSONObject(payload)
        val accountsArray = root.getJSONArray("accounts")
        for (i in 0 until accountsArray.length()) {
            val obj = accountsArray.getJSONObject(i)
            val account = Account(
                id = obj.getString("id"),
                issuer = obj.optString("issuer", ""),
                accountName = obj.optString("accountName", ""),
                secret = obj.getString("secret"),
                otpType = OtpType.valueOf(obj.getString("otpType")),
                digits = obj.optInt("digits", 6),
                period = obj.optInt("period", 30),
                counter = obj.optLong("counter", 0),
                algorithm = Algorithm.valueOf(obj.getString("algorithm"))
            )
            secretEncryption.saveAccount(account)
        }
    }
}
