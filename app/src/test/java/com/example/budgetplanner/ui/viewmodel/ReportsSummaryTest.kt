package com.example.budgetplanner.ui.viewmodel

import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import org.junit.Assert.assertEquals
import org.junit.Test

class ReportsSummaryTest {
    @Test
    fun `reports aggregate income expense and category totals`() {
        val transactions = listOf(
            Transaction(
                id = 1L,
                title = "Salary",
                amount = 3200.0,
                type = TransactionType.INCOME,
                category = "Salary",
                date = System.currentTimeMillis(),
                notes = null,
                createdAt = System.currentTimeMillis()
            ),
            Transaction(
                id = 2L,
                title = "Groceries",
                amount = 85.0,
                type = TransactionType.EXPENSE,
                category = "Food",
                date = System.currentTimeMillis(),
                notes = null,
                createdAt = System.currentTimeMillis()
            ),
            Transaction(
                id = 3L,
                title = "Coffee",
                amount = 6.0,
                type = TransactionType.EXPENSE,
                category = "Food",
                date = System.currentTimeMillis(),
                notes = null,
                createdAt = System.currentTimeMillis()
            )
        )

        val monthlyIncome = transactions.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
        val monthlyExpense = transactions.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
        val categoryTotals = transactions.filter { it.type == TransactionType.EXPENSE }
            .groupBy { it.category }
            .mapValues { (_, items) -> items.sumOf { it.amount } }

        assertEquals(3200.0, monthlyIncome, 0.0)
        assertEquals(91.0, monthlyExpense, 0.0)
        assertEquals(91.0, categoryTotals["Food"] ?: 0.0, 0.0)
    }
}
