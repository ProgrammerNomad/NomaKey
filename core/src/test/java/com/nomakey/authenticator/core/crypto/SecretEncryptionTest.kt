package com.nomakey.authenticator.core.crypto

import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SecretEncryptionTest {

    private val encryption = SecretEncryption(FakeKeystoreManager())

    @Test
    fun saveAndLoad_roundTrip() {
        val account = Account(
            id = "test-id",
            issuer = "GitHub",
            accountName = "user@example.com",
            secret = "JBSWY3DPEHPK3PXP",
            otpType = OtpType.TOTP,
            group = "Work",
            tags = listOf("dev", "2fa")
        )
        encryption.saveAccount(account)
        val loaded = encryption.getAllAccounts()
        assertEquals(1, loaded.size)
        assertEquals(account.copy(), loaded[0])
    }

    @Test
    fun deserialize_legacyArray_migratesToVersioned() {
        val legacy = """[{"id":"1","issuer":"Test","accountName":"a","secret":"JBSWY3DPEHPK3PXP","otpType":"TOTP","digits":6,"period":30,"counter":0,"algorithm":"SHA1","createdAt":1}]"""
        val fake = FakeKeystoreManager()
        fake.putString("encrypted_accounts", legacy)
        val enc = SecretEncryption(fake)
        val accounts = enc.getAllAccounts()
        assertEquals(1, accounts.size)
        val stored = fake.getString("encrypted_accounts")!!
        assertTrue(stored.contains("schemaVersion"))
    }

    @Test
    fun deleteAccount_removesEntry() {
        val account = Account(
            id = "del-id",
            issuer = "X",
            accountName = "Y",
            secret = "JBSWY3DPEHPK3PXP",
            otpType = OtpType.TOTP
        )
        encryption.saveAccount(account)
        encryption.deleteAccount("del-id")
        assertTrue(encryption.getAllAccounts().isEmpty())
    }
}
