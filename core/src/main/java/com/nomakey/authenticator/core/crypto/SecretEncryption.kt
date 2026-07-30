package com.nomakey.authenticator.core.crypto

import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import org.json.JSONArray
import org.json.JSONObject

/**
 * Handles encryption and storage of OTP secrets
 * Uses KeystoreManager for secure storage
 */
class SecretEncryption(private val keystoreManager: KeystoreStorage) {

    /**
     * Save an account securely
     */
    fun saveAccount(account: Account) {
        val accounts = getAllAccounts().toMutableList()
        accounts.removeAll { it.id == account.id }
        accounts.add(account)
        val json = serializeAccounts(accounts)
        keystoreManager.putString(KEY_ACCOUNTS, json)
    }

    /**
     * Get all accounts
     */
    fun getAllAccounts(): List<Account> {
        val json = keystoreManager.getString(KEY_ACCOUNTS) ?: return emptyList()
        return deserializeAccounts(json)
    }

    /**
     * Get account by ID
     */
    fun getAccount(id: String): Account? {
        return getAllAccounts().find { it.id == id }
    }

    /**
     * Delete an account
     */
    fun deleteAccount(id: String) {
        val accounts = getAllAccounts().filter { it.id != id }
        val json = serializeAccounts(accounts)
        keystoreManager.putString(KEY_ACCOUNTS, json)
    }

    /**
     * Clear all accounts
     */
    fun clearAllAccounts() {
        keystoreManager.remove(KEY_ACCOUNTS)
    }

    /**
     * Export all accounts as versioned JSON string.
     */
    fun exportAccountsJson(): String = serializeAccounts(getAllAccounts())

    /**
     * Import accounts from versioned JSON string.
     */
    fun importAccountsJson(json: String): Int {
        val accounts = deserializeAccounts(json)
        accounts.forEach { saveAccount(it) }
        return accounts.size
    }

    /**
     * Serialize accounts to versioned JSON envelope
     */
    fun serializeAccounts(accounts: List<Account>): String {
        val root = JSONObject().apply {
            put("schemaVersion", CURRENT_SCHEMA_VERSION)
            put("accounts", JSONArray().apply {
                accounts.forEach { account ->
                    put(serializeAccount(account))
                }
            })
        }
        return root.toString()
    }

    private fun serializeAccount(account: Account): JSONObject {
        return JSONObject().apply {
            put("id", account.id)
            put("issuer", account.issuer)
            put("accountName", account.accountName)
            put("secret", account.secret)
            put("otpType", account.otpType.name)
            put("digits", account.digits)
            put("period", account.period)
            put("counter", account.counter)
            put("algorithm", account.algorithm.name)
            put("createdAt", account.createdAt)
            if (account.group != null) put("group", account.group)
            put("tags", JSONArray(account.tags))
            if (account.iconKey != null) put("iconKey", account.iconKey)
        }
    }

    /**
     * Deserialize accounts from JSON with schema migration support
     */
    fun deserializeAccounts(json: String): List<Account> {
        val trimmed = json.trim()
        if (trimmed.isEmpty()) return emptyList()

        return try {
            when {
                trimmed.startsWith("{") -> deserializeVersioned(trimmed)
                trimmed.startsWith("[") -> migrateLegacyArray(JSONArray(trimmed))
                else -> throw StorageException("Unrecognized accounts JSON format")
            }
        } catch (e: StorageException) {
            throw e
        } catch (e: Exception) {
            throw StorageException("Failed to parse stored accounts", e)
        }
    }

    private fun deserializeVersioned(json: String): List<Account> {
        val root = JSONObject(json)
        val version = root.optInt("schemaVersion", 1)
        if (version > CURRENT_SCHEMA_VERSION) {
            throw StorageException("Unsupported schema version: $version")
        }
        val accountsArray = root.optJSONArray("accounts") ?: JSONArray()
        return parseAccountArray(accountsArray)
    }

    private fun migrateLegacyArray(jsonArray: JSONArray): List<Account> {
        val accounts = parseAccountArray(jsonArray)
        if (accounts.isNotEmpty()) {
            keystoreManager.putString(KEY_ACCOUNTS, serializeAccounts(accounts))
        }
        return accounts
    }

    private fun parseAccountArray(jsonArray: JSONArray): List<Account> {
        val accounts = mutableListOf<Account>()
        for (i in 0 until jsonArray.length()) {
            accounts.add(parseAccount(jsonArray.getJSONObject(i)))
        }
        return accounts
    }

    private fun parseAccount(jsonObject: JSONObject): Account {
        val otpTypeRaw = jsonObject.optString("otpType", OtpType.TOTP.name)
        val algorithmRaw = jsonObject.optString("algorithm", Algorithm.SHA1.name)

        val otpType = runCatching { OtpType.valueOf(otpTypeRaw) }
            .getOrElse { throw StorageException("Invalid otpType: $otpTypeRaw") }
        val algorithm = runCatching { Algorithm.valueOf(algorithmRaw) }
            .getOrElse { throw StorageException("Invalid algorithm: $algorithmRaw") }

        val tagsArray = jsonObject.optJSONArray("tags")
        val tags = mutableListOf<String>()
        if (tagsArray != null) {
            for (i in 0 until tagsArray.length()) {
                tags.add(tagsArray.getString(i))
            }
        }

        val groupValue = jsonObject.opt("group")
        val iconValue = jsonObject.opt("iconKey")

        return Account(
            id = jsonObject.getString("id"),
            issuer = jsonObject.optString("issuer", ""),
            accountName = jsonObject.optString("accountName", ""),
            secret = jsonObject.getString("secret"),
            otpType = otpType,
            digits = jsonObject.optInt("digits", 6),
            period = jsonObject.optInt("period", 30),
            counter = jsonObject.optLong("counter", 0L),
            algorithm = algorithm,
            createdAt = jsonObject.optLong("createdAt", System.currentTimeMillis()),
            group = if (groupValue == null || groupValue == JSONObject.NULL) null else groupValue.toString(),
            tags = tags,
            iconKey = if (iconValue == null || iconValue == JSONObject.NULL) null else iconValue.toString()
        )
    }

    companion object {
        private const val KEY_ACCOUNTS = "encrypted_accounts"
        const val CURRENT_SCHEMA_VERSION = 1
    }
}
