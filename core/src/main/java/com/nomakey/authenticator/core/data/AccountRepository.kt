package com.nomakey.authenticator.core.data

import com.nomakey.authenticator.core.crypto.SecretEncryption
import com.nomakey.authenticator.core.crypto.StorageException
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.AccountValidation
import java.util.UUID

/**
 * Repository for OTP account CRUD with validation and error handling.
 */
class AccountRepository(
    private val secretEncryption: SecretEncryption
) {

    fun getAllAccounts(): Result<List<Account>> = runCatching {
        secretEncryption.getAllAccounts()
    }.fold(
        onSuccess = { Result.success(it) },
        onFailure = { Result.failure(StorageException("Failed to load accounts", it)) }
    )

    fun getAccount(id: String): Result<Account?> = runCatching {
        secretEncryption.getAccount(id)
    }.fold(
        onSuccess = { Result.success(it) },
        onFailure = { Result.failure(StorageException("Failed to load account", it)) }
    )

    fun saveAccount(account: Account): Result<Account> {
        return AccountValidation.validate(account).fold(
            onSuccess = { valid ->
                runCatching { secretEncryption.saveAccount(valid) }
                    .fold(
                        onSuccess = { Result.success(valid) },
                        onFailure = { Result.failure(StorageException("Failed to save account", it)) }
                    )
            },
            onFailure = { Result.failure(it) }
        )
    }

    fun deleteAccount(id: String): Result<Unit> = runCatching {
        secretEncryption.deleteAccount(id)
    }.fold(
        onSuccess = { Result.success(Unit) },
        onFailure = { Result.failure(StorageException("Failed to delete account", it)) }
    )

    fun incrementHotpCounter(id: String): Result<Account> {
        val account = secretEncryption.getAccount(id)
            ?: return Result.failure(IllegalArgumentException("Account not found"))
        if (account.otpType != com.nomakey.authenticator.core.model.OtpType.HOTP) {
            return Result.failure(IllegalArgumentException("Account is not HOTP"))
        }
        val updated = account.copy(counter = account.counter + 1)
        return saveAccount(updated)
    }

    fun createAccount(
        issuer: String,
        accountName: String,
        secret: String,
        otpType: com.nomakey.authenticator.core.model.OtpType,
        digits: Int = 6,
        period: Int = 30,
        counter: Long = 0,
        algorithm: com.nomakey.authenticator.core.model.Algorithm = com.nomakey.authenticator.core.model.Algorithm.SHA1,
        group: String? = null,
        tags: List<String> = emptyList(),
        iconKey: String? = null
    ): Result<Account> {
        val account = Account(
            id = UUID.randomUUID().toString(),
            issuer = issuer.trim(),
            accountName = accountName.trim(),
            secret = secret.trim().uppercase(),
            otpType = otpType,
            digits = digits,
            period = period,
            counter = counter,
            algorithm = algorithm,
            group = group?.trim()?.takeIf { it.isNotEmpty() },
            tags = tags.map { it.trim() }.filter { it.isNotEmpty() },
            iconKey = iconKey
        )
        return saveAccount(account)
    }
}
