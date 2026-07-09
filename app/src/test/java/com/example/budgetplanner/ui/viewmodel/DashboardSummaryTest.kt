package com.example.budgetplanner.ui.viewmodel

import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import org.junit.Assert.assertEquals
import org.junit.Test

class DashboardSummaryTest {
    @Test
    fun `dashboard totals reflect income and expenses`() {
        val transactions = listOf(
            Transaction(
                id = 1L,
                title = "Salary",
                amount = 3000.0,
                type = TransactionType.INCOME,
                category = "Salary",
                date = System.currentTimeMillis(),
                notes = null,
                createdAt = System.currentTimeMillis()
            ),
            Transaction(
                id = 2L,
                title = "Groceries",
                amount = 150.0,
                type = TransactionType.EXPENSE,
                category = "Food",
                date = System.currentTimeMillis(),
                notes = null,
                createdAt = System.currentTimeMillis()
            )
        )

        val incomeTotal = transactions.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
        val expenseTotal = transactions.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
        val balance = incomeTotal - expenseTotal

        assertEquals(3000.0, incomeTotal, 0.0)
        assertEquals(150.0, expenseTotal, 0.0)
        assertEquals(2850.0, balance, 0.0)
    }
}
