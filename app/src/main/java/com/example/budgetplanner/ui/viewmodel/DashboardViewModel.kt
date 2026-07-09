package com.example.budgetplanner.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.budgetplanner.data.repository.TransactionRepository
import com.example.budgetplanner.domain.model.Transaction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DashboardUiState(
    val transactions: List<Transaction> = emptyList(),
    val incomeTotal: Double = 0.0,
    val expenseTotal: Double = 0.0,
    val balance: Double = 0.0,
    val isLoading: Boolean = false
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val transactionRepository: TransactionRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState(isLoading = true))
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(
                transactionRepository.observeTransactions(),
                transactionRepository.observeIncomeTotal(),
                transactionRepository.observeExpenseTotal(),
                transactionRepository.observeBalance()
            ) { transactions, income, expenses, balance ->
                DashboardUiState(
                    transactions = transactions,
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
