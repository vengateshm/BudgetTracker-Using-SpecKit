package com.example.budgetplanner.domain.util

import com.example.budgetplanner.domain.model.Transaction

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String>
)

object TransactionValidator {
    fun validate(transaction: Transaction): ValidationResult {
        val errors = mutableListOf<String>()

        if (transaction.title.trim().isEmpty()) {
            errors.add("Title is required")
        }

        if (transaction.amount <= 0.0) {
            errors.add("Amount must be greater than zero")
        }

        if (transaction.category.trim().isEmpty()) {
            errors.add("Category is required")
        }

        if (transaction.type.name.isBlank()) {
            errors.add("Transaction type is required")
        }

        return ValidationResult(
            isValid = errors.isEmpty(),
            errors = errors
        )
    }
}
