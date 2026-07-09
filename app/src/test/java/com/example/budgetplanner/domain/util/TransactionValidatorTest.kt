package com.example.budgetplanner.domain.util

import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TransactionValidatorTest {
    @Test
    fun `valid transaction passes validation`() {
        val transaction = Transaction(
            id = 0L,
            title = "Salary",
            amount = 2500.0,
            type = TransactionType.INCOME,
            category = "Salary",
            date = System.currentTimeMillis(),
            notes = null,
            createdAt = System.currentTimeMillis()
        )

        val result = TransactionValidator.validate(transaction)

        assertTrue(result.isValid)
        assertTrue(result.errors.isEmpty())
    }

    @Test
    fun `invalid transaction is rejected`() {
        val transaction = Transaction(
            id = 0L,
            title = "",
            amount = -10.0,
            type = TransactionType.EXPENSE,
            category = "",
            date = System.currentTimeMillis(),
            notes = null,
            createdAt = System.currentTimeMillis()
        )

        val result = TransactionValidator.validate(transaction)

        assertFalse(result.isValid)
        assertFalse(result.errors.isEmpty())
    }
}
