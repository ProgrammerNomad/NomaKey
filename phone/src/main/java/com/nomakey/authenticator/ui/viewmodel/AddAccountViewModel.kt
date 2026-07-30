package com.nomakey.authenticator.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nomakey.authenticator.core.data.AccountRepository
import com.nomakey.authenticator.core.model.Algorithm
import com.nomakey.authenticator.core.model.OtpType
import com.nomakey.authenticator.core.otp.OtpAuthParser
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AddAccountUiState(
    val isSaving: Boolean = false,
    val errorMessage: String? = null,
    val success: Boolean = false
)

class AddAccountViewModel(
    private val repository: AccountRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddAccountUiState())
    val uiState: StateFlow<AddAccountUiState> = _uiState.asStateFlow()

    fun saveFromOtpAuthUri(uri: String, onSuccess: () -> Unit) {
        viewModelScope.launch {
            _uiState.value = AddAccountUiState(isSaving = true)
            OtpAuthParser.parse(uri).fold(
                onSuccess = { parsed ->
                    repository.createAccount(
                        issuer = parsed.issuer,
                        accountName = parsed.accountName,
                        secret = parsed.secret,
                        otpType = parsed.otpType,
                        digits = parsed.digits,
                        period = parsed.period,
                        counter = parsed.counter,
                        algorithm = parsed.algorithm
                    ).fold(
                        onSuccess = {
                            _uiState.value = AddAccountUiState(success = true)
                            onSuccess()
                        },
                        onFailure = { error ->
                            _uiState.value = AddAccountUiState(errorMessage = error.message)
                        }
                    )
                },
                onFailure = { error ->
                    _uiState.value = AddAccountUiState(errorMessage = error.message)
                }
            )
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
            _uiState.value = AddAccountUiState(isSaving = true)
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
                    _uiState.value = AddAccountUiState(success = true)
                    onSuccess()
                },
                onFailure = { error ->
                    _uiState.value = AddAccountUiState(errorMessage = error.message)
                }
            )
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}
