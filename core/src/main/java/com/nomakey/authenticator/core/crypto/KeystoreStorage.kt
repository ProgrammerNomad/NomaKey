package com.nomakey.authenticator.core.crypto

/**
 * Abstraction for encrypted key-value storage.
 */
interface KeystoreStorage {
    fun putString(key: String, value: String)
    fun getString(key: String, defaultValue: String? = null): String?
    fun remove(key: String)
    fun clear()
    fun contains(key: String): Boolean
}
