package com.example.financetracker.presentation.expenses

import androidx.lifecycle.ViewModel
import com.example.financetracker.domain.ExpenseRepository
import com.example.financetracker.domain.FakeExpenseRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class ExpensesViewModel(
    private val repository: ExpenseRepository = FakeExpenseRepository()
) : ViewModel() {
    private val _uiState = MutableStateFlow(ExpensesUiState())
    val uiState: StateFlow<ExpensesUiState> = _uiState

    init {
        loadExpenses()
    }

    private fun loadExpenses() {
        _uiState.value = ExpensesUiState(
            expenses = repository.getExpenses()
        )
    }
}