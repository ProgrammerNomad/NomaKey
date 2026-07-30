package com.nomakey.authenticator.core.crypto

/**
 * Thrown when encrypted account storage read/write fails.
 */
class StorageException(
    message: String,
    cause: Throwable? = null
) : Exception(message, cause)
