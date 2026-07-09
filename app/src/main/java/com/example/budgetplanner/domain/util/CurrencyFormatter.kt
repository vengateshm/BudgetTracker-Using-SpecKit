package com.example.budgetplanner.domain.util

import java.text.NumberFormat
import java.util.Locale

object CurrencyFormatter {
    fun format(value: Double, currencyCode: String = "USD"): String {
        val locale = Locale.US
        val format = NumberFormat.getCurrencyInstance(locale)
        format.currency = java.util.Currency.getInstance(currencyCode.takeIf { it.isNotBlank() } ?: "USD")
        return format.format(value)
    }
}
