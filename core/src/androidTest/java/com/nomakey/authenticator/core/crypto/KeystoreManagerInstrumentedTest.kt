package com.nomakey.authenticator.core.crypto

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class KeystoreManagerInstrumentedTest {

    @Test
    fun putGet_roundTrip() {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val manager = KeystoreManager(context)
        manager.putString("test_key", "test_value")
        assertEquals("test_value", manager.getString("test_key"))
        assertTrue(manager.contains("test_key"))
        manager.remove("test_key")
        assertEquals(null, manager.getString("test_key"))
    }
}
