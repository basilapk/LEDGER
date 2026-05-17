package com.example.ledger.data.repository

import com.example.ledger.data.local.dao.CustomerDao
import com.example.ledger.data.local.dao.TransactionDao
import com.example.ledger.data.local.entities.Customer
import com.example.ledger.data.local.entities.Transaction
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.tasks.await

class LedgerRepository(
    private val customerDao: CustomerDao,
    private val transactionDao: TransactionDao,
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance(),
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {
    private val userId: String? get() = auth.currentUser?.uid

    val allCustomers: Flow<List<Customer>> = customerDao.getAllCustomers()
    val allTransactions: Flow<List<Transaction>> = transactionDao.getAllTransactions()
    val totalCredit: Flow<Double?> = transactionDao.getTotalCredit()
    val totalCollection: Flow<Double?> = transactionDao.getTotalCollection()

    fun searchCustomers(query: String): Flow<List<Customer>> = customerDao.searchCustomers(query)

    suspend fun getCustomerById(id: Long): Customer? = customerDao.getCustomerById(id)

    suspend fun insertCustomer(customer: Customer): Long {
        val id = customerDao.insertCustomer(customer)
        userId?.let { uid ->
            val firestoreCustomer = customer.copy(id = id)
            firestore.collection("users").document(uid)
                .collection("customers").document(id.toString())
                .set(firestoreCustomer)
        }
        return id
    }

    suspend fun updateCustomer(customer: Customer) {
        customerDao.updateCustomer(customer)
        userId?.let { uid ->
            firestore.collection("users").document(uid)
                .collection("customers").document(customer.id.toString())
                .set(customer)
        }
    }

    suspend fun deleteCustomer(customer: Customer) {
        customerDao.deleteCustomer(customer)
        userId?.let { uid ->
            firestore.collection("users").document(uid)
                .collection("customers").document(customer.id.toString())
                .delete()
        }
    }

    fun getTransactionsForCustomer(customerId: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsForCustomer(customerId)

    suspend fun insertTransaction(transaction: Transaction): Long {
        val id = transactionDao.insertTransaction(transaction)
        userId?.let { uid ->
            val firestoreTransaction = transaction.copy(id = id)
            firestore.collection("users").document(uid)
                .collection("transactions").document(id.toString())
                .set(firestoreTransaction)
        }
        return id
    }

    suspend fun deleteTransaction(transaction: Transaction) {
        transactionDao.deleteTransaction(transaction)
        userId?.let { uid ->
            firestore.collection("users").document(uid)
                .collection("transactions").document(transaction.id.toString())
                .delete()
        }
    }

    fun getCustomerTotalCredit(customerId: Long): Flow<Double?> =
        transactionDao.getCustomerTotalCredit(customerId)

    fun getCustomerTotalCollection(customerId: Long): Flow<Double?> =
        transactionDao.getCustomerTotalCollection(customerId)

    suspend fun syncFromFirestore() {
        val uid = userId ?: return
        
        // Sync Customers
        val customersSnapshot = firestore.collection("users").document(uid)
            .collection("customers").get().await()
        val customers = customersSnapshot.toObjects(Customer::class.java)
        for (customer in customers) {
            customerDao.insertCustomer(customer)
        }

        // Sync Transactions
        val transactionsSnapshot = firestore.collection("users").document(uid)
            .collection("transactions").get().await()
        val transactions = transactionsSnapshot.toObjects(Transaction::class.java)
        for (transaction in transactions) {
            transactionDao.insertTransaction(transaction)
        }
    }
}
