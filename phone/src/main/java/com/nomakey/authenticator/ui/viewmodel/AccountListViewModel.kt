package com.nomakey.authenticator.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nomakey.authenticator.core.data.AccountRepository
import com.nomakey.authenticator.core.model.Account
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AccountListUiState(
    val accounts: List<Account> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)

class AccountListViewModel(
    private val repository: AccountRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AccountListUiState())
    val uiState: StateFlow<AccountListUiState> = _uiState.asStateFlow()

    private var allAccounts: List<Account> = emptyList()

    fun loadAccounts() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
            repository.getAllAccounts()
                .onSuccess { accounts ->
                    allAccounts = accounts
                    applyFilter()
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(isLoading = false, errorMessage = error.message)
                    }
                }
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        applyFilter()
    }

    private fun applyFilter() {
        val query = _uiState.value.searchQuery.trim().lowercase()
        val filtered = if (query.isEmpty()) {
            allAccounts
        } else {
            allAccounts.filter { account ->
                account.issuer.lowercase().contains(query) ||
                    account.accountName.lowercase().contains(query) ||
                    account.group?.lowercase()?.contains(query) == true ||
                    account.tags.any { it.lowercase().contains(query) }
            }
        }
        _uiState.update { it.copy(accounts = filtered, isLoading = false) }
    }

    fun deleteAccount(id: String) {
        viewModelScope.launch {
            val removed = allAccounts.find { it.id == id }
            repository.deleteAccount(id)
                .onSuccess {
                    lastDeletedAccount = removed
                    allAccounts = allAccounts.filter { it.id != id }
                    applyFilter()
                }
                .onFailure { error ->
                    _uiState.update { it.copy(errorMessage = error.message) }
                }
        }
    }

    private var lastDeletedAccount: Account? = null

    fun undoDelete() {
        val account = lastDeletedAccount ?: return
        viewModelScope.launch {
            repository.saveAccount(account).onSuccess {
                lastDeletedAccount = null
                loadAccounts()
            }
        }
    }

    fun clearUndoBuffer() {
        lastDeletedAccount = null
    }

    fun incrementHotpCounter(id: String) {
        viewModelScope.launch {
            repository.incrementHotpCounter(id)
                .onSuccess { updated ->
                    allAccounts = allAccounts.map { if (it.id == id) updated else it }
                    applyFilter()
                }
                .onFailure { error ->
                    _uiState.update { it.copy(errorMessage = error.message) }
                }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }
}
