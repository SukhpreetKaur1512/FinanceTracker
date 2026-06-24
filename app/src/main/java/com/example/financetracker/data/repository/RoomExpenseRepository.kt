package com.example.financetracker.data.repository

import com.example.financetracker.data.local.ExpenseDao
import com.example.financetracker.data.local.toEntity
import com.example.financetracker.data.local.toExpense
import com.example.financetracker.domain.ExpenseRepository
import com.example.financetracker.presentation.expenses.Expense

class RoomExpenseRepository(private val expenseDao: ExpenseDao): ExpenseRepository {
    override suspend fun getExpenses(): List<Expense> {
        return expenseDao.getExpenses().map{
            it.toExpense()
        }
    }

    override suspend fun addExpense(expense: Expense) {
       expenseDao.insertExpense(expense.toEntity())
    }

    override suspend fun getTotalAmount(): Double {
        return expenseDao.getExpenses()
            .sumOf { it.amount }
    }
}