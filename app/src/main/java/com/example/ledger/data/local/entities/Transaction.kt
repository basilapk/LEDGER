package com.example.ledger.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val customerId: Long = 0,
    val amount: Double = 0.0,
    val type: String = "", // "CREDIT_GIVEN" or "PAYMENT_RECEIVED"
    val notes: String? = null,
    val timestamp: Long = System.currentTimeMillis()
)

object TransactionType {
    const val CREDIT_GIVEN = "CREDIT_GIVEN"
    const val PAYMENT_RECEIVED = "PAYMENT_RECEIVED"
}
