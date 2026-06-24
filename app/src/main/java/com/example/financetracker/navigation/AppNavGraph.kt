package com.example.financetracker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.financetracker.presentation.AddExpenseScreen
import com.example.financetracker.presentation.DashboardScreen
import com.example.financetracker.presentation.ExpensesScreen

@Composable
fun AppNavGraph(){
    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = "dashboard")
    {
        composable("dashboard") {
            DashboardScreen()
        }
        composable("expenses") {
            ExpensesScreen()
        }
        composable("add_expense") {
            AddExpenseScreen()
        }
    }
}