package com.nomakey.authenticator.core.otp

import org.junit.Assert.assertEquals
import org.junit.Test

class HotpGeneratorTest {

    private val secret = "12345678901234567890".toByteArray(Charsets.UTF_8)

    @Test
    fun generate_rfc4226_counter0() {
        val code = HotpGenerator.generate(
            secret = secret,
            counter = 0,
            digits = 6,
            algorithm = "HmacSHA1"
        )
        assertEquals("755224", code)
    }

    @Test
    fun generate_rfc4226_counter1() {
        val code = HotpGenerator.generate(
            secret = secret,
            counter = 1,
            digits = 6,
            algorithm = "HmacSHA1"
        )
        assertEquals("287082", code)
    }
}
