package com.nomakey.authenticator.core.otp

import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class OtpAuthParserTest {

    @Test
    fun parse_totpUri() {
        val uri = "otpauth://totp/Issuer:user@example.com?secret=JBSWY3DPEHPK3PXP&issuer=Issuer&algorithm=SHA1&digits=6&period=30"
        val parsed = OtpAuthParser.parse(uri).getOrThrow()
        assertEquals("Issuer", parsed.issuer)
        assertEquals("user@example.com", parsed.accountName)
        assertEquals("JBSWY3DPEHPK3PXP", parsed.secret)
        assertEquals(OtpType.TOTP, parsed.otpType)
        assertEquals(Algorithm.SHA1, parsed.algorithm)
    }
}
