package com.example.ledger.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ledger.data.repository.LedgerRepository
import kotlinx.coroutines.launch

class MainViewModel(private val repository: LedgerRepository) : ViewModel() {
    fun syncData() {
        viewModelScope.launch {
            repository.syncFromFirestore()
        }
    }
}
