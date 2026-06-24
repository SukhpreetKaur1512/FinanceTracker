package com.example.financetracker.presentation.dashboard

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun DashboardScreen(
    onNavigateToExpenses: () -> Unit,
    onNavigateToAdd: () -> Unit,
    viewModel: DashboardViewModel = viewModel()
) {
    val state = viewModel.uiState.collectAsState().value

    Column(
        modifier = Modifier
            .fillMaxSize()
                )
    {
        Text("Dashboard")

        if (state.isLoading) {
            Text("Loading...")
        } else {
            Text("Total Balance: ₹${state.totalBalance}")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = onNavigateToExpenses) {
            Text("Go to Expenses")
        }

        Button(onClick = onNavigateToAdd) {
            Text("Add Expense")
        }
    }
}
