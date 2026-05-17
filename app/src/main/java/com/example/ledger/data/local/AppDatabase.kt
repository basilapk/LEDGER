package com.example.ledger.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.ledger.data.local.dao.CustomerDao
import com.example.ledger.data.local.dao.TransactionDao
import com.example.ledger.data.local.entities.Customer
import com.example.ledger.data.local.entities.Transaction

@Database(entities = [Customer::class, Transaction::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun customerDao(): CustomerDao
    abstract fun transactionDao(): TransactionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "ledger_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
