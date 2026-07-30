package com.nomakey.authenticator.core.otp

import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import java.net.URI
import java.net.URLDecoder

/**
 * Parses otpauth:// URIs from QR codes and manual entry.
 */
object OtpAuthParser {

    data class ParsedOtpAuth(
        val issuer: String,
        val accountName: String,
        val secret: String,
        val otpType: OtpType,
        val digits: Int,
        val period: Int,
        val counter: Long,
        val algorithm: Algorithm
    )

    fun parse(uriString: String): Result<ParsedOtpAuth> = runCatching {
        val uri = URI(uriString.trim())
        require(uri.scheme.equals("otpauth", ignoreCase = true)) {
            "URI must use otpauth scheme"
        }

        val type = uri.host?.uppercase() ?: throw IllegalArgumentException("Missing OTP type")
        val otpType = when (type) {
            "TOTP" -> OtpType.TOTP
            "HOTP" -> OtpType.HOTP
            else -> throw IllegalArgumentException("Unsupported OTP type: $type")
        }

        val params = parseQuery(uri.rawQuery)
        val secret = params["secret"]?.uppercase()
            ?: throw IllegalArgumentException("Missing secret parameter")

        val pathLabel = uri.path?.removePrefix("/").orEmpty()
        val labelIssuer = pathLabel.substringBefore(":", "").trim()
        val labelAccount = pathLabel.substringAfter(":", pathLabel).trim()

        val issuer = (params["issuer"] ?: labelIssuer).trim()
        val accountName = labelAccount.ifBlank { issuer }

        val digits = params["digits"]?.toIntOrNull() ?: 6
        val period = params["period"]?.toIntOrNull() ?: 30
        val counter = params["counter"]?.toLongOrNull() ?: 0L
        val algorithm = when (params["algorithm"]?.uppercase()) {
            "SHA256" -> Algorithm.SHA256
            "SHA512" -> Algorithm.SHA512
            null, "SHA1" -> Algorithm.SHA1
            else -> throw IllegalArgumentException("Unsupported algorithm")
        }

        ParsedOtpAuth(
            issuer = issuer,
            accountName = accountName,
            secret = secret,
            otpType = otpType,
            digits = digits,
            period = period,
            counter = counter,
            algorithm = algorithm
        )
    }

    private fun parseQuery(rawQuery: String?): Map<String, String> {
        if (rawQuery.isNullOrBlank()) return emptyMap()
        return rawQuery.split("&").mapNotNull { pair ->
            val parts = pair.split("=", limit = 2)
            if (parts.size == 2) {
                URLDecoder.decode(parts[0], Charsets.UTF_8.name()) to
                    URLDecoder.decode(parts[1], Charsets.UTF_8.name())
            } else {
                null
            }
        }.toMap()
    }
}
