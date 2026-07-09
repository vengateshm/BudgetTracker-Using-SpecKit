package com.example.budgetplanner.data.repository

import com.example.budgetplanner.data.local.dao.TransactionDao
import com.example.budgetplanner.data.local.entity.TransactionEntity
import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class RoomTransactionRepositoryTest {
    @Test
    fun `create update and delete transaction work correctly`() = runBlocking {
        val dao = FakeTransactionDao()
        val repository = RoomTransactionRepository(dao)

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

        val createdId = repository.createTransaction(transaction)
        val created = repository.getTransaction(createdId)

        assertEquals("Salary", created?.title)
        assertEquals(2500.0, created?.amount ?: 0.0, 0.0)

        repository.updateTransaction(created!!.copy(title = "Bonus"))
        val updated = repository.getTransaction(createdId)

        assertEquals("Bonus", updated?.title)

        repository.deleteTransaction(createdId)
        assertNull(repository.getTransaction(createdId))
    }

    private class FakeTransactionDao : TransactionDao {
        private val transactions = mutableListOf<TransactionEntity>()
        private val stateFlow = MutableStateFlow<List<TransactionEntity>>(emptyList())

        override suspend fun insertTransaction(transaction: TransactionEntity): Long {
            val id = if (transaction.id == 0L) (transactions.size + 1).toLong() else transaction.id
            val entity = transaction.copy(id = id)
            transactions.removeIf { it.id == entity.id }
            transactions.add(entity)
            stateFlow.value = transactions.toList()
            return id
        }

        override suspend fun updateTransaction(transaction: TransactionEntity) {
            transactions.removeIf { it.id == transaction.id }
            transactions.add(transaction)
            stateFlow.value = transactions.toList()
        }

        override suspend fun deleteTransaction(id: Long) {
            transactions.removeIf { it.id == id }
            stateFlow.value = transactions.toList()
        }

        override suspend fun getTransaction(id: Long): TransactionEntity? = transactions.firstOrNull { it.id == id }

        override fun observeTransactions(): Flow<List<TransactionEntity>> = stateFlow

        override fun observeIncomeTotal(): Flow<Double> = flowOf(
            transactions.sumOf { entity -> if (entity.type == "INCOME") entity.amount else 0.0 }
        )

        override fun observeExpenseTotal(): Flow<Double> = flowOf(
            transactions.sumOf { entity -> if (entity.type == "EXPENSE") entity.amount else 0.0 }
        )

        override fun observeBalance(): Flow<Double> = flowOf(
            transactions.sumOf { entity ->
                if (entity.type == "INCOME") entity.amount else -entity.amount
            }
        )
    }
}
