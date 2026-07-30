package com.nomakey.authenticator.security

import android.content.Context
import com.nomakey.authenticator.core.crypto.KeystoreManager

/**
 * Manages app lock settings and lock state.
 */
class AppLockManager(
    private val context: Context,
    private val keystoreManager: KeystoreManager
) {
    private var lastUnlockTimeMillis: Long = System.currentTimeMillis()

    fun isAppLockEnabled(): Boolean =
        keystoreManager.getString(KEY_APP_LOCK_ENABLED, "false") == "true"

    fun setAppLockEnabled(enabled: Boolean) {
        keystoreManager.putString(KEY_APP_LOCK_ENABLED, enabled.toString())
        if (enabled) {
            recordUnlock()
        }
    }

    fun getAutoLockTimeoutMinutes(): Int =
        keystoreManager.getString(KEY_AUTO_LOCK_MINUTES, "5")?.toIntOrNull() ?: 5

    fun setAutoLockTimeoutMinutes(minutes: Int) {
        keystoreManager.putString(KEY_AUTO_LOCK_MINUTES, minutes.coerceAtLeast(1).toString())
    }

    fun isScreenshotBlockEnabled(): Boolean =
        keystoreManager.getString(KEY_SCREENSHOT_BLOCK, "true") != "false"

    fun setScreenshotBlockEnabled(enabled: Boolean) {
        keystoreManager.putString(KEY_SCREENSHOT_BLOCK, enabled.toString())
    }

    fun getPinHash(): String? = keystoreManager.getString(KEY_PIN_HASH)

    fun setPinHash(hash: String) {
        keystoreManager.putString(KEY_PIN_HASH, hash)
    }

    fun hasPin(): Boolean = !getPinHash().isNullOrBlank()

    fun verifyPin(pin: String): Boolean {
        val stored = getPinHash() ?: return false
        return stored == hashPin(pin)
    }

    fun setPin(pin: String) {
        setPinHash(hashPin(pin))
    }

    fun recordUnlock() {
        lastUnlockTimeMillis = System.currentTimeMillis()
    }

    fun shouldShowLock(): Boolean {
        if (!isAppLockEnabled()) return false
        val timeoutMs = getAutoLockTimeoutMinutes() * 60_000L
        return System.currentTimeMillis() - lastUnlockTimeMillis > timeoutMs
    }

    fun lockNow() {
        lastUnlockTimeMillis = 0L
    }

    private fun hashPin(pin: String): String {
        val digest = java.security.MessageDigest.getInstance("SHA-256")
        val bytes = digest.digest(pin.toByteArray(Charsets.UTF_8))
        return bytes.joinToString("") { "%02x".format(it) }
    }

    companion object {
        private const val KEY_APP_LOCK_ENABLED = "app_lock_enabled"
        private const val KEY_AUTO_LOCK_MINUTES = "auto_lock_minutes"
        private const val KEY_SCREENSHOT_BLOCK = "screenshot_block"
        private const val KEY_PIN_HASH = "pin_hash"
    }
}
