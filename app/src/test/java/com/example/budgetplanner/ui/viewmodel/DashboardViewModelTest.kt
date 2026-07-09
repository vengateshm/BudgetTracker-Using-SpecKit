package com.example.budgetplanner.ui.viewmodel

import com.example.budgetplanner.data.repository.TransactionRepository
import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class DashboardViewModelTest {
    @OptIn(ExperimentalCoroutinesApi::class)
    @Before
    fun setUp() {
        Dispatchers.setMain(StandardTestDispatcher())
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    @Test
    fun `dashboard state reflects repository totals`() = runTest {
        val transactionsFlow = MutableStateFlow(listOf(Transaction(
            id = 1L,
            title = "Salary",
            amount = 3000.0,
            type = TransactionType.INCOME,
            category = "Salary",
            date = System.currentTimeMillis(),
            notes = null,
            createdAt = System.currentTimeMillis()
        )))
        val incomeFlow = MutableStateFlow(3000.0)
        val expenseFlow = MutableStateFlow(0.0)
        val balanceFlow = MutableStateFlow(3000.0)

        val repository = FakeTransactionRepository(
            transactionsFlow = transactionsFlow,
            incomeFlow = incomeFlow,
            expenseFlow = expenseFlow,
            balanceFlow = balanceFlow
        )

        val viewModel = DashboardViewModel(repository)
        advanceUntilIdle()

        val state = viewModel.uiState.value

        assertEquals(3000.0, state.incomeTotal, 0.0)
        assertEquals(0.0, state.expenseTotal, 0.0)
        assertEquals(3000.0, state.balance, 0.0)
    }

    private class FakeTransactionRepository(
        private val transactionsFlow: MutableStateFlow<List<Transaction>>,
        private val incomeFlow: MutableStateFlow<Double>,
        private val expenseFlow: MutableStateFlow<Double>,
        private val balanceFlow: MutableStateFlow<Double>
    ) : TransactionRepository {
        override suspend fun createTransaction(transaction: Transaction): Long = 1L
        override suspend fun updateTransaction(transaction: Transaction) = Unit
        override suspend fun deleteTransaction(id: Long) = Unit
        override suspend fun getTransaction(id: Long): Transaction? = null
        override fun observeTransactions(): Flow<List<Transaction>> = transactionsFlow
        override fun observeIncomeTotal(): Flow<Double> = incomeFlow
        override fun observeExpenseTotal(): Flow<Double> = expenseFlow
        override fun observeBalance(): Flow<Double> = balanceFlow
    }
}
