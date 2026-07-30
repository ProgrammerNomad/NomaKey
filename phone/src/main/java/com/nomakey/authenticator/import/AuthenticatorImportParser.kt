package com.nomakey.authenticator.import

import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

/**
 * Import accounts exported from other authenticator apps (Google Authenticator migration, etc.)
 */
object AuthenticatorImportParser {

    fun parseGoogleAuthenticatorMigration(uri: String): Result<List<Account>> = runCatching {
        require(uri.startsWith("otpauth-migration://")) {
            "Not a Google Authenticator migration URI"
        }
        val dataParam = uri.substringAfter("data=", "")
        if (dataParam.isEmpty()) throw IllegalArgumentException("Missing migration data")
        val decoded = android.util.Base64.decode(
            java.net.URLDecoder.decode(dataParam, Charsets.UTF_8.name()),
            android.util.Base64.DEFAULT
        )
        parseGoogleMigrationPayload(decoded)
    }

    fun parseAegisJson(json: String): Result<List<Account>> = runCatching {
        val root = JSONObject(json)
        val db = root.getJSONObject("db")
        val entries = db.getJSONArray("entries")
        val accounts = mutableListOf<Account>()
        for (i in 0 until entries.length()) {
            val entry = entries.getJSONObject(i)
            val info = entry.getJSONObject("info")
            accounts.add(
                Account(
                    id = UUID.randomUUID().toString(),
                    issuer = info.optString("issuer", ""),
                    accountName = info.optString("name", ""),
                    secret = info.getString("secret"),
                    otpType = if (info.optString("type", "totp").equals("hotp", true)) OtpType.HOTP else OtpType.TOTP,
                    digits = info.optInt("digits", 6),
                    period = info.optInt("period", 30),
                    counter = info.optLong("counter", 0),
                    algorithm = when (info.optString("algo", "SHA1").uppercase()) {
                        "SHA256" -> Algorithm.SHA256
                        "SHA512" -> Algorithm.SHA512
                        else -> Algorithm.SHA1
                    }
                )
            )
        }
        accounts
    }

    private fun parseGoogleMigrationPayload(payload: ByteArray): List<Account> {
        // Simplified migration parser for otpauth-migration payloads
        val text = String(payload, Charsets.UTF_8)
        val accounts = mutableListOf<Account>()
        val otpauthPattern = Regex("otpauth://[^\\s\"']+")
        otpauthPattern.findAll(text).forEach { match ->
            com.nomakey.authenticator.core.otp.OtpAuthParser.parse(match.value)
                .onSuccess { parsed ->
                    accounts.add(
                        Account(
                            id = UUID.randomUUID().toString(),
                            issuer = parsed.issuer,
                            accountName = parsed.accountName,
                            secret = parsed.secret,
                            otpType = parsed.otpType,
                            digits = parsed.digits,
                            period = parsed.period,
                            counter = parsed.counter,
                            algorithm = parsed.algorithm
                        )
                    )
                }
        }
        if (accounts.isEmpty()) {
            throw IllegalArgumentException("No accounts found in migration payload")
        }
        return accounts
    }
}
