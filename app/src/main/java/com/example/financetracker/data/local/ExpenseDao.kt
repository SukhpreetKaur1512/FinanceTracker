package com.example.financetracker.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ExpenseDao {

    @Query("SELECT * FROM expenses")
    suspend fun getExpenses(): List<ExpenseEntity>

    @Insert
    suspend fun insertExpense(expense: ExpenseEntity)

    @Query("SELECT COUNT(*) FROM expenses")
    suspend fun getCount(): Int
}