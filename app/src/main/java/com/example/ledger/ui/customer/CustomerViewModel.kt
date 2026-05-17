package com.example.ledger.ui.customer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ledger.data.local.entities.Customer
import com.example.ledger.data.repository.LedgerRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class CustomerViewModel(private val repository: LedgerRepository) : ViewModel() {
    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val customers: StateFlow<List<Customer>> = _searchQuery
        .debounce(300)
        .flatMapLatest { query ->
            if (query.isBlank()) {
                repository.allCustomers
            } else {
                repository.searchCustomers(query)
            }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun addCustomer(name: String, phoneNumber: String, address: String?) {
        viewModelScope.launch {
            repository.insertCustomer(Customer(name = name, phoneNumber = phoneNumber, address = address))
        }
    }

    fun getCustomerById(id: Long) = flow {
        emit(repository.getCustomerById(id))
    }
}
