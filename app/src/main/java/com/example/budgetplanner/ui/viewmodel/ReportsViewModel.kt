package com.example.budgetplanner.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.budgetplanner.data.repository.TransactionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ReportsUiState(
    val incomeTotal: Double = 0.0,
    val expenseTotal: Double = 0.0,
    val balance: Double = 0.0,
    val isLoading: Boolean = false
)

@HiltViewModel
class ReportsViewModel @Inject constructor(
    private val transactionRepository: TransactionRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(ReportsUiState(isLoading = true))
    val uiState: StateFlow<ReportsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                transactionRepository.observeIncomeTotal(),
                transactionRepository.observeExpenseTotal(),
                transactionRepository.observeBalance()
            ) { income, expenses, balance ->
                ReportsUiState(
                    incomeTotal = income,
                    expenseTotal = expenses,
                    balance = balance,
                    isLoading = false
                )
            }.collectLatest { state ->
                _uiState.update { state }
            }
        }
    }
}
