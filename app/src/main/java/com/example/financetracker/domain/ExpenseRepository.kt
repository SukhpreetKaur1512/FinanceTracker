package com.example.financetracker.domain

import com.example.financetracker.presentation.expenses.Expense

interface ExpenseRepository {
    fun getExpenses(): List<Expense>
    fun getTotalAmount(): Double
}