package com.example.financetracker.presentation.dashboard

import androidx.lifecycle.ViewModel
import com.example.financetracker.domain.ExpenseRepository
import com.example.financetracker.domain.FakeExpenseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

class DashboardViewModel(private val repository: ExpenseRepository = FakeExpenseRepository()) :
    ViewModel() {
    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState

    init {
        loadData()
    }

    private fun loadData() {
        val total = repository.getTotalAmount()
        _uiState.update { it.copy(totalBalance = total, isLoading = false) }
    }

}