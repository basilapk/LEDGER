package com.example.ledger

import android.app.Application
import com.example.ledger.data.local.AppDatabase
import com.example.ledger.data.repository.AuthRepository
import com.example.ledger.data.repository.LedgerRepository

class LedgerApplication : Application() {
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { LedgerRepository(database.customerDao(), database.transactionDao()) }
    val authRepository by lazy { AuthRepository() }
}
