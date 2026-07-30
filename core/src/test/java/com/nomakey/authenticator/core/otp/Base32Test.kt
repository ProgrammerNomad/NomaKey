package com.nomakey.authenticator.core.otp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test

class Base32Test {

    @Test
    fun encodeDecode_roundTrip() {
        val original = "Hello".toByteArray(Charsets.UTF_8)
        val encoded = Base32.encode(original)
        val decoded = Base32.decode(encoded)
        assertEquals(String(original), String(decoded))
    }

    @Test
    fun decode_knownSecret() {
        val decoded = Base32.decode("JBSWY3DPEHPK3PXP")
        assertEquals(10, decoded.size)
    }

    @Test
    fun decode_invalidCharacter_throws() {
        assertThrows(IllegalArgumentException::class.java) {
            Base32.decode("INVALID!")
        }
    }
}
