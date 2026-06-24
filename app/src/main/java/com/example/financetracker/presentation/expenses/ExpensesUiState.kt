package com.example.financetracker.presentation.expenses

data class ExpensesUiState(
    val expenses: List<Expense> = emptyList(),
    val isLoading: Boolean = false
)
