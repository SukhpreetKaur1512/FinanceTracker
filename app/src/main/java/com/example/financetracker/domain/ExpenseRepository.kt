package com.example.financetracker.domain

import com.example.financetracker.presentation.expenses.Expense

interface ExpenseRepository {

    suspend fun getExpenses(): List<Expense>

    suspend fun addExpense(expense: Expense)

    suspend fun getTotalAmount(): Double
}