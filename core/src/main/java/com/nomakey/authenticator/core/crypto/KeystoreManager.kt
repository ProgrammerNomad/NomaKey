package com.nomakey.authenticator.core.crypto

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

/**
 * Manager for secure storage using EncryptedSharedPreferences
 * All secrets are encrypted with AES-256-GCM
 */
class KeystoreManager(private val context: Context) : KeystoreStorage {

    private val masterKey by lazy {
        MasterKey.Builder(context)
            .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
            .build()
    }

    private val encryptedPrefs by lazy {
        EncryptedSharedPreferences.create(
            context,
            PREFS_NAME,
            masterKey,
            EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
            EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
        )
    }

    /**
     * Store encrypted value
     */
    override fun putString(key: String, value: String) {
        encryptedPrefs.edit().putString(key, value).apply()
    }

    /**
     * Retrieve encrypted value
     */
    override fun getString(key: String, defaultValue: String?): String? {
        return encryptedPrefs.getString(key, defaultValue)
    }

    /**
     * Remove encrypted value
     */
    override fun remove(key: String) {
        encryptedPrefs.edit().remove(key).apply()
    }

    /**
     * Clear all encrypted data
     */
    override fun clear() {
        encryptedPrefs.edit().clear().apply()
    }

    /**
     * Check if key exists
     */
    override fun contains(key: String): Boolean {
        return encryptedPrefs.contains(key)
    }

    companion object {
        private const val PREFS_NAME = "nomakey_secure_prefs"
    }
}


