package com.example.budgetplanner.domain.model

data class AppSettings(
    val id: Long = 1L,
    val darkThemeEnabled: Boolean = false,
    val currencyCode: String = "USD"
)
