package com.nomakey.authenticator.core.otp

import org.junit.Assert.assertEquals
import org.junit.Test

class TotpGeneratorTest {

    private val secret = "12345678901234567890".toByteArray(Charsets.UTF_8)

    @Test
    fun generate_rfc6238_sha1_6digits() {
        // T = 59 seconds (counter = 1 for 30s period from epoch... actually 59/30 = 1)
        val timeMillis = 59_000L
        val code = TotpGenerator.generate(
            secret = secret,
            currentTimeMillis = timeMillis,
            period = 30,
            digits = 8,
            algorithm = "HmacSHA1"
        )
        assertEquals("94287082", code)
    }

    @Test
    fun generate_rfc6238_sha1_6digits_short() {
        val timeMillis = 59_000L
        val code = TotpGenerator.generate(
            secret = secret,
            currentTimeMillis = timeMillis,
            period = 30,
            digits = 6,
            algorithm = "HmacSHA1"
        )
        assertEquals("287082", code)
    }

    @Test
    fun getRemainingSeconds_atPeriodStart() {
        val remaining = TotpGenerator.getRemainingSeconds(currentTimeMillis = 30_000L, period = 30)
        assertEquals(30, remaining)
    }
}
