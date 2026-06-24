package com.example.financetracker.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.financetracker.presentation.addexpenses.AddExpenseScreen
import com.example.financetracker.presentation.dashboard.DashboardScreen
import com.example.financetracker.presentation.expenses.ExpensesScreen

@Composable
fun AppNavGraph(){
    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = "dashboard")
    {
        composable("dashboard") {
            DashboardScreen(
                onNavigateToExpenses = {
                    navController.navigate("expenses")
                },
                onNavigateToAdd = {
                    navController.navigate("add_expense")
                }
            )
        }
        composable("expenses") {
            ExpensesScreen()
        }
        composable("add_expense") {
            AddExpenseScreen()
        }
    }
}