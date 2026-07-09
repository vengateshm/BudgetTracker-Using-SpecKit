package com.example.budgetplanner.data.repository

import com.example.budgetplanner.data.local.dao.TransactionDao
import com.example.budgetplanner.data.local.entity.TransactionEntity
import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

interface TransactionRepository {
    suspend fun createTransaction(transaction: Transaction): Long
    suspend fun updateTransaction(transaction: Transaction)
    suspend fun deleteTransaction(id: Long)
    suspend fun getTransaction(id: Long): Transaction?
    fun observeTransactions(): Flow<List<Transaction>>
    fun observeIncomeTotal(): Flow<Double>
    fun observeExpenseTotal(): Flow<Double>
    fun observeBalance(): Flow<Double>
}

class RoomTransactionRepository(
    private val transactionDao: TransactionDao
) : TransactionRepository {
    override suspend fun createTransaction(transaction: Transaction): Long {
        val entity = transaction.toEntity()
        return transactionDao.insertTransaction(entity)
    }

    override suspend fun updateTransaction(transaction: Transaction) {
        transactionDao.updateTransaction(transaction.toEntity())
    }

    override suspend fun deleteTransaction(id: Long) {
        transactionDao.deleteTransaction(id)
    }

    override suspend fun getTransaction(id: Long): Transaction? {
        return transactionDao.getTransaction(id)?.toDomainModel()
    }

    override fun observeTransactions(): Flow<List<Transaction>> {
        return transactionDao.observeTransactions().map { list -> list.map { entity -> entity.toDomainModel() } }
    }

    override fun observeIncomeTotal(): Flow<Double> = transactionDao.observeIncomeTotal()

    override fun observeExpenseTotal(): Flow<Double> = transactionDao.observeExpenseTotal()

    override fun observeBalance(): Flow<Double> = transactionDao.observeBalance()

    private fun Transaction.toEntity(): TransactionEntity = TransactionEntity(
        id = id,
        title = title,
        amount = amount,
        type = type.name,
        category = category,
        date = date,
        notes = notes,
        createdAt = createdAt
    )

    private fun TransactionEntity.toDomainModel(): Transaction = Transaction(
        id = id,
        title = title,
        amount = amount,
        type = TransactionType.valueOf(type),
        category = category,
        date = date,
        notes = notes,
        createdAt = createdAt
    )
}
