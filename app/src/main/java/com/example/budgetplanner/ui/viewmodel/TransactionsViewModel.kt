package com.example.budgetplanner.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.budgetplanner.data.repository.TransactionRepository
import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.util.TransactionValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TransactionsUiState(
    val transactions: List<Transaction> = emptyList(),
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val error: String? = null,
    val selectedTransactionId: Long? = null
)

@HiltViewModel
class TransactionsViewModel @Inject constructor(
    private val transactionRepository: TransactionRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(TransactionsUiState(isLoading = true))
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            transactionRepository.observeTransactions().collectLatest { transactions ->
                _uiState.update {
                    it.copy(transactions = transactions, isLoading = false, error = null)
                }
            }
        }
    }

    fun createOrUpdateTransaction(transaction: Transaction) {
        val validation = TransactionValidator.validate(transaction)
        if (!validation.isValid) {
            _uiState.update { it.copy(error = validation.errors.firstOrNull()) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true) }
            if (transaction.id == 0L) {
                transactionRepository.createTransaction(transaction)
            } else {
                transactionRepository.updateTransaction(transaction)
            }
            _uiState.update { it.copy(isSaving = false, error = null) }
        }
    }

    fun deleteTransaction(id: Long) {
        viewModelScope.launch {
            transactionRepository.deleteTransaction(id)
            _uiState.update { it.copy(selectedTransactionId = null) }
        }
    }

    fun selectTransaction(id: Long) {
        _uiState.update { it.copy(selectedTransactionId = id) }
    }
}
