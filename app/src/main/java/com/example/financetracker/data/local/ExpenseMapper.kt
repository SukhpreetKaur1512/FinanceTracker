package com.example.financetracker.data.local

import com.example.financetracker.presentation.expenses.Expense

fun ExpenseEntity.toExpense(): Expense {
    return Expense(
        id = id,
        title = title,
        amount = amount
    )
}

fun Expense.toEntity(): ExpenseEntity {
    return ExpenseEntity(
        id = id,
        title = title,
        amount = amount
    )
}