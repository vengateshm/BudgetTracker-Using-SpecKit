package com.example.budgetplanner.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "app_settings")
data class AppSettingsEntity(
    @PrimaryKey
    val id: Long = 1L,
    val darkThemeEnabled: Boolean,
    val currencyCode: String
)
