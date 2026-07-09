package com.example.budgetplanner.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.budgetplanner.data.local.dao.AppSettingsDao
import com.example.budgetplanner.data.local.dao.TransactionDao
import com.example.budgetplanner.data.local.entity.AppSettingsEntity
import com.example.budgetplanner.data.local.entity.TransactionEntity

@Database(
    entities = [TransactionEntity::class, AppSettingsEntity::class],
    version = 1,
    exportSchema = false
)
abstract class BudgetPlannerDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun appSettingsDao(): AppSettingsDao
}
