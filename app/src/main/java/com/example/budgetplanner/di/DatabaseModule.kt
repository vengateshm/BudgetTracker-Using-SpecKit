package com.example.budgetplanner.di

import android.content.Context
import androidx.room.Room
import com.example.budgetplanner.data.local.dao.AppSettingsDao
import com.example.budgetplanner.data.local.dao.TransactionDao
import com.example.budgetplanner.data.local.database.BudgetPlannerDatabase
import com.example.budgetplanner.data.repository.RoomSettingsRepository
import com.example.budgetplanner.data.repository.RoomTransactionRepository
import com.example.budgetplanner.data.repository.SettingsRepository
import com.example.budgetplanner.data.repository.TransactionRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BudgetPlannerDatabase {
        return Room.databaseBuilder(
            context,
            BudgetPlannerDatabase::class.java,
            "budget_planner_db"
        ).build()
    }

    @Provides
    fun provideTransactionDao(database: BudgetPlannerDatabase): TransactionDao = database.transactionDao()

    @Provides
    fun provideAppSettingsDao(database: BudgetPlannerDatabase): AppSettingsDao = database.appSettingsDao()

    @Provides
    fun provideTransactionRepository(transactionDao: TransactionDao): TransactionRepository {
        return RoomTransactionRepository(transactionDao)
    }

    @Provides
    fun provideSettingsRepository(appSettingsDao: AppSettingsDao): SettingsRepository {
        return RoomSettingsRepository(appSettingsDao)
    }
}
