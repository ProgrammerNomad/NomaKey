package com.nomakey.authenticator.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nomakey.authenticator.core.data.AccountRepository
import com.nomakey.authenticator.core.model.Account
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.core.otp.OtpAuthParser
import com.nomakey.authenticator.import.AuthenticatorImportParser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class AddAccountUiState(
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val success: Boolean = false,
    val pendingAccount: Account? = null,
    val pendingImport: List<Account> = emptyList(),
    val duplicateAccount: Account? = null,
    val importSkipped: Int = 0
)

class AddAccountViewModel(
    private val repository: AccountRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddAccountUiState())
    val uiState: StateFlow<AddAccountUiState> = _uiState.asStateFlow()

    fun parseQrForPreview(uri: String) {
        viewModelScope.launch {
            if (uri.startsWith("otpauth-migration://")) {
                AuthenticatorImportParser.parseGoogleAuthenticatorMigration(uri)
                    .onSuccess { accounts ->
                        _uiState.update { it.copy(pendingImport = accounts, errorMessage = null) }
                    }
                    .onFailure { e -> _uiState.update { it.copy(errorMessage = e.message) } }
                return@launch
            }
            OtpAuthParser.parse(uri).fold(
                onSuccess = { parsed ->
                    val account = Account(
                        id = UUID.randomUUID().toString(),
                        issuer = parsed.issuer,
                        accountName = parsed.accountName,
                        secret = parsed.secret,
                        otpType = parsed.otpType,
                        digits = parsed.digits,
                        period = parsed.period,
                        counter = parsed.counter,
                        algorithm = parsed.algorithm
                    )
                    val duplicate = findDuplicate(account)
                    _uiState.update {
                        it.copy(pendingAccount = account, duplicateAccount = duplicate, errorMessage = null)
                    }
                },
                onFailure = { e -> _uiState.update { it.copy(errorMessage = e.message) } }
            )
        }
    }

    fun savePendingAccount(replaceDuplicate: Boolean = false, onSuccess: () -> Unit) {
        val pending = _uiState.value.pendingAccount ?: return
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            if (replaceDuplicate) {
                _uiState.value.duplicateAccount?.let { repository.deleteAccount(it.id) }
            }
            repository.saveAccount(pending).fold(
                onSuccess = {
                    _uiState.update { AddAccountUiState(success = true) }
                    onSuccess()
                },
                onFailure = { e -> _uiState.update { it.copy(isSaving = false, errorMessage = e.message) } }
            )
        }
    }

    fun saveFromOtpAuthUri(uri: String, onSuccess: () -> Unit) {
        parseQrForPreview(uri)
        if (_uiState.value.pendingAccount != null) {
            savePendingAccount(onSuccess = onSuccess)
        }
    }

    fun saveManual(
        issuer: String,
        accountName: String,
        secret: String,
        otpType: OtpType,
        digits: Int,
        period: Int,
        algorithm: Algorithm,
        group: String?,
        tags: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            repository.createAccount(
                issuer = issuer,
                accountName = accountName,
                secret = secret,
                otpType = otpType,
                digits = digits,
                period = period,
                algorithm = algorithm,
                group = group,
                tags = tags.split(",").map { it.trim() }.filter { it.isNotEmpty() }
            ).fold(
                onSuccess = {
                    _uiState.update { AddAccountUiState(success = true) }
                    onSuccess()
                },
                onFailure = { error ->
                    _uiState.update { it.copy(isSaving = false, errorMessage = error.message) }
                }
            )
        }
    }

    fun parseImportText(text: String) {
        val result = when {
            text.startsWith("otpauth-migration://") ->
                AuthenticatorImportParser.parseGoogleAuthenticatorMigration(text)
            else -> AuthenticatorImportParser.parseAegisJson(text)
        }
        result.fold(
            onSuccess = { accounts -> _uiState.update { it.copy(pendingImport = accounts, errorMessage = null) } },
            onFailure = { e -> _uiState.update { it.copy(errorMessage = e.message) } }
        )
    }

    fun importPending(onSuccess: (imported: Int, skipped: Int) -> Unit) {
        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            var imported = 0
            var skipped = 0
            _uiState.value.pendingImport.forEach { account ->
                if (findDuplicate(account) != null) {
                    skipped++
                } else {
                    repository.saveAccount(account).onSuccess { imported++ }
                }
            }
            _uiState.update {
                it.copy(isSaving = false, pendingImport = emptyList(), importSkipped = skipped, success = imported > 0)
            }
            onSuccess(imported, skipped)
        }
    }

    fun clearPending() {
        _uiState.update { it.copy(pendingAccount = null, duplicateAccount = null, pendingImport = emptyList()) }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private fun findDuplicate(account: Account): Account? {
        val existing = repository.getAllAccounts().getOrNull() ?: return null
        return existing.find {
            it.issuer.equals(account.issuer, ignoreCase = true) &&
                it.accountName.equals(account.accountName, ignoreCase = true)
        }
    }
}
