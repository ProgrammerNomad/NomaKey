package com.nomakey.authenticator.core.model

/**
 * Validates account fields before persistence.
 */
object AccountValidation {

    private val VALID_DIGITS = setOf(6, 8)
    private val VALID_PERIODS = setOf(30, 60)

    fun validate(account: Account): Result<Account> {
        if (account.issuer.isBlank() && account.accountName.isBlank()) {
            return Result.failure(IllegalArgumentException("Issuer or account name is required"))
        }
        if (account.secret.isBlank()) {
            return Result.failure(IllegalArgumentException("Secret is required"))
        }
        if (account.digits !in VALID_DIGITS) {
            return Result.failure(IllegalArgumentException("Digits must be 6 or 8"))
        }
        if (account.otpType == OtpType.TOTP && account.period !in VALID_PERIODS) {
            return Result.failure(IllegalArgumentException("Period must be 30 or 60 seconds for TOTP"))
        }
        if (account.counter < 0) {
            return Result.failure(IllegalArgumentException("Counter cannot be negative"))
        }
        return Result.success(account)
    }
}
