package com.example.ledger.ui.transaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ledger.data.local.entities.Transaction
import com.example.ledger.data.local.entities.TransactionType
import com.example.ledger.data.repository.LedgerRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class TransactionViewModel(private val repository: LedgerRepository) : ViewModel() {

    fun getTransactionsForCustomer(customerId: Long): StateFlow<List<Transaction>> =
        repository.getTransactionsForCustomer(customerId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addTransaction(customerId: Long, amount: Double, type: String, notes: String?) {
        viewModelScope.launch {
            repository.insertTransaction(
                Transaction(
                    customerId = customerId,
                    amount = amount,
                    type = type,
                    notes = notes
                )
            )
        }
    }

    fun getCustomerTotalCredit(customerId: Long): StateFlow<Double> =
        repository.getCustomerTotalCredit(customerId)
            .map { it ?: 0.0 }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    fun getCustomerTotalCollection(customerId: Long): StateFlow<Double> =
        repository.getCustomerTotalCollection(customerId)
            .map { it ?: 0.0 }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)
}
