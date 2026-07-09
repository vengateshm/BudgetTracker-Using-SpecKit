package com.example.budgetplanner.domain.model

data class Transaction(
    val id: Long = 0L,
    val title: String,
    val amount: Double,
    val type: TransactionType,
    val category: String,
    val date: Long,
    val notes: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)
