package com.nomakey.authenticator.backup

import android.content.Context
import com.nomakey.authenticator.core.crypto.SecretEncryption
import org.json.JSONObject
import java.io.File
import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

/**
 * Manages backup status and encrypted export/import.
 */
class BackupManager(
    private val context: Context,
    private val secretEncryption: SecretEncryption
) {

    fun isBackupAvailable(): Boolean {
        return context.applicationInfo.flags and android.content.pm.ApplicationInfo.FLAG_ALLOW_BACKUP != 0
    }

    fun getBackupStatusMessage(): String {
        return if (isBackupAvailable()) {
            "Android system backup is enabled. Data is encrypted by Google Backup when configured."
        } else {
            "Android system backup is disabled for this app."
        }
    }

    fun exportEncrypted(password: String): Result<String> = runCatching {
        require(password.length >= 8) { "Password must be at least 8 characters" }
        val accountsJson = secretEncryption.exportAccountsJson()
        val encrypted = encryptWithPassword(accountsJson, password)
        val exportDir = File(context.filesDir, "exports").apply { mkdirs() }
        val file = File(exportDir, "nomakey_backup_${System.currentTimeMillis()}.nkb")
        file.writeText(encrypted)
        file.absolutePath
    }

    fun importEncrypted(password: String, encryptedPayload: String): Result<Int> = runCatching {
        val decrypted = decryptWithPassword(encryptedPayload, password)
        secretEncryption.importAccountsJson(decrypted)
    }

    private fun encryptWithPassword(plainText: String, password: String): String {
        val salt = ByteArray(16).also { SecureRandom().nextBytes(it) }
        val iv = ByteArray(12).also { SecureRandom().nextBytes(it) }
        val key = deriveKey(password, salt)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.ENCRYPT_MODE, key, GCMParameterSpec(128, iv))
        val encrypted = cipher.doFinal(plainText.toByteArray(Charsets.UTF_8))

        val root = JSONObject().apply {
            put("salt", android.util.Base64.encodeToString(salt, android.util.Base64.NO_WRAP))
            put("iv", android.util.Base64.encodeToString(iv, android.util.Base64.NO_WRAP))
            put("payload", android.util.Base64.encodeToString(encrypted, android.util.Base64.NO_WRAP))
        }
        return root.toString()
    }

    private fun decryptWithPassword(payload: String, password: String): String {
        val root = JSONObject(payload)
        val salt = android.util.Base64.decode(root.getString("salt"), android.util.Base64.NO_WRAP)
        val iv = android.util.Base64.decode(root.getString("iv"), android.util.Base64.NO_WRAP)
        val encrypted = android.util.Base64.decode(root.getString("payload"), android.util.Base64.NO_WRAP)
        val key = deriveKey(password, salt)

        val cipher = Cipher.getInstance("AES/GCM/NoPadding")
        cipher.init(Cipher.DECRYPT_MODE, key, GCMParameterSpec(128, iv))
        val decrypted = cipher.doFinal(encrypted)
        return String(decrypted, Charsets.UTF_8)
    }

    private fun deriveKey(password: String, salt: ByteArray): SecretKeySpec {
        val factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256")
        val spec = PBEKeySpec(password.toCharArray(), salt, 100_000, 256)
        val secret = factory.generateSecret(spec)
        return SecretKeySpec(secret.encoded, "AES")
    }
}
