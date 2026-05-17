package com.example.ledger.data.local.dao

import androidx.room.*
import com.example.ledger.data.local.entities.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<Transaction>>

    @Query("SELECT * FROM transactions WHERE customerId = :customerId ORDER BY timestamp DESC")
    fun getTransactionsForCustomer(customerId: Long): Flow<List<Transaction>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: Transaction): Long

    @Delete
    suspend fun deleteTransaction(transaction: Transaction)

    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'CREDIT_GIVEN'")
    fun getTotalCredit(): Flow<Double?>

    @Query("SELECT SUM(amount) FROM transactions WHERE type = 'PAYMENT_RECEIVED'")
    fun getTotalCollection(): Flow<Double?>

    @Query("SELECT SUM(amount) FROM transactions WHERE customerId = :customerId AND type = 'CREDIT_GIVEN'")
    fun getCustomerTotalCredit(customerId: Long): Flow<Double?>

    @Query("SELECT SUM(amount) FROM transactions WHERE customerId = :customerId AND type = 'PAYMENT_RECEIVED'")
    fun getCustomerTotalCollection(customerId: Long): Flow<Double?>
}
