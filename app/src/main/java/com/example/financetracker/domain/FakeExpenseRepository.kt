package com.example.financetracker.domain

import com.example.financetracker.presentation.expenses.Expense

class FakeExpenseRepository : ExpenseRepository {

    private val expenses = listOf(
        Expense("1", "Coffee", 120.0),
        Expense("2", "Groceries", 850.0),
        Expense("3", "Transport", 300.0),
        Expense("4", "Internet", 999.0)
    )

    override suspend fun getExpenses(): List<Expense> {
        return expenses
    }

    override suspend fun addExpense(expense: Expense) {
        TODO("Not yet implemented")
    }

    override suspend fun getTotalAmount(): Double {
        return expenses.sumOf { it.amount }
    }
}