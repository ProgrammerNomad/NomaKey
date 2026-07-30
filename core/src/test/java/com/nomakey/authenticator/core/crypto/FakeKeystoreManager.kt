package com.nomakey.authenticator.core.crypto

import java.util.concurrent.ConcurrentHashMap

class FakeKeystoreManager : KeystoreStorage {
    private val store = ConcurrentHashMap<String, String>()

    override fun putString(key: String, value: String) {
        store[key] = value
    }

    override fun getString(key: String, defaultValue: String?): String? {
        return store[key] ?: defaultValue
    }

    override fun remove(key: String) {
        store.remove(key)
    }

    override fun clear() {
        store.clear()
    }

    override fun contains(key: String): Boolean = store.containsKey(key)
}
