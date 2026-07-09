package com.example.budgetplanner.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.budgetplanner.data.repository.TransactionRepository
import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import com.example.budgetplanner.domain.util.TransactionValidator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class TransactionFormUiState(
    val title: String = "",
    val amount: String = "",
    val type: TransactionType = TransactionType.EXPENSE,
    val category: String = "",
    val date: Long = System.currentTimeMillis(),
    val notes: String = "",
    val isSaving: Boolean = false,
    val error: String? = null,
    val isValid: Boolean = false
)

@HiltViewModel
class TransactionFormViewModel @Inject constructor(
    private val transactionRepository: TransactionRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(TransactionFormUiState())
    val uiState = _uiState.asStateFlow()

    fun updateTitle(title: String) {
        _uiState.update { it.copy(title = title, error = null) }
        validateCurrentState()
    }

    fun updateAmount(amount: String) {
        _uiState.update { it.copy(amount = amount, error = null) }
        validateCurrentState()
    }

    fun updateType(type: TransactionType) {
        _uiState.update { it.copy(type = type, error = null) }
        validateCurrentState()
    }

    fun updateCategory(category: String) {
        _uiState.update { it.copy(category = category, error = null) }
        validateCurrentState()
    }

    fun updateDate(date: Long) {
        _uiState.update { it.copy(date = date, error = null) }
    }

    fun updateNotes(notes: String) {
        _uiState.update { it.copy(notes = notes, error = null) }
    }

    fun submitTransaction(existingTransaction: Transaction? = null) {
        val current = _uiState.value
        val parsedAmount = current.amount.toDoubleOrNull() ?: 0.0
        val transaction = Transaction(
            id = existingTransaction?.id ?: 0L,
            title = current.title.trim(),
            amount = parsedAmount,
            type = current.type,
            category = current.category.trim(),
            date = current.date,
            notes = current.notes.takeIf { it.isNotBlank() },
            createdAt = existingTransaction?.createdAt ?: System.currentTimeMillis()
        )

        val validation = TransactionValidator.validate(transaction)
        if (!validation.isValid) {
            _uiState.update { it.copy(error = validation.errors.firstOrNull()) }
            return
        }

        viewModelScope.launch {
            _uiState.update { it.copy(isSaving = true, error = null) }
            if (existingTransaction == null) {
                transactionRepository.createTransaction(transaction)
            } else {
                transactionRepository.updateTransaction(transaction)
            }
            _uiState.update { it.copy(isSaving = false, isValid = true) }
        }
    }

    fun setExistingTransaction(transaction: Transaction) {
        _uiState.update {
            it.copy(
                title = transaction.title,
                amount = transaction.amount.toString(),
                type = transaction.type,
                category = transaction.category,
                date = transaction.date,
                notes = transaction.notes.orEmpty(),
                error = null
            )
        }
        validateCurrentState()
    }

    private fun validateCurrentState() {
        val current = _uiState.value
        val amount = current.amount.toDoubleOrNull() ?: 0.0
        val transaction = Transaction(
            id = 0L,
            title = current.title.trim(),
            amount = amount,
            type = current.type,
            category = current.category.trim(),
            date = current.date,
            notes = current.notes.takeIf { it.isNotBlank() },
            createdAt = System.currentTimeMillis()
        )
        val validation = TransactionValidator.validate(transaction)
        _uiState.update { it.copy(isValid = validation.isValid) }
    }
}
