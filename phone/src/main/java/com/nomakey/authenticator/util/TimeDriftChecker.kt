package com.nomakey.authenticator.util

/**
 * Detects significant device clock drift that could affect TOTP codes.
 */
object TimeDriftChecker {

    private const val WARNING_THRESHOLD_SECONDS = 30

    fun getDriftWarning(lastKnownServerTimeMillis: Long?): String? {
        if (lastKnownServerTimeMillis == null) return null
        val driftSeconds = kotlin.math.abs(System.currentTimeMillis() - lastKnownServerTimeMillis) / 1000
        return if (driftSeconds > WARNING_THRESHOLD_SECONDS) {
            "Device clock may be off by ${driftSeconds}s. TOTP codes may be incorrect."
        } else {
            null
        }
    }
}
