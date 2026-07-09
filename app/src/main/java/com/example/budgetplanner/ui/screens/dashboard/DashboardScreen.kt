package com.example.budgetplanner.ui.screens.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.budgetplanner.domain.util.CurrencyFormatter
import com.example.budgetplanner.ui.navigation.Screen
import com.example.budgetplanner.ui.viewmodel.DashboardViewModel
import com.example.budgetplanner.ui.viewmodel.SettingsViewModel

@Composable
fun DashboardScreen(
    navController: NavController,
    viewModel: DashboardViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    val settingsState by settingsViewModel.uiState.collectAsState()
    val currencyCode = settingsState.currencyCode.takeIf { it.isNotBlank() } ?: "USD"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .semantics(mergeDescendants = true) {},
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(text = "Dashboard", style = MaterialTheme.typography.headlineMedium)

        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                SummaryCard(title = "Balance", value = CurrencyFormatter.format(state.balance, currencyCode))
                SummaryCard(title = "Income", value = CurrencyFormatter.format(state.incomeTotal, currencyCode))
                SummaryCard(title = "Expenses", value = CurrencyFormatter.format(state.expenseTotal, currencyCode))
            }

            if (state.transactions.isEmpty()) {
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp)) {
                        Text("No transactions yet")
                        Text("Add your first transaction to see updates here.")
                    }
                }
            } else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(state.transactions.take(5)) { transaction ->
                        Card(modifier = Modifier.fillMaxWidth()) {
                            Column(Modifier.padding(16.dp)) {
                                Text(transaction.title, style = MaterialTheme.typography.titleMedium)
                                Text("${transaction.type.name} • ${transaction.category}")
                            }
                        }
                    }
                }
            }
        }

        OutlinedButton(
            onClick = { navController.navigate(Screen.Transactions.route) },
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "Open transactions" }
        ) {
            Text("View Transactions")
        }
    }
}

@Composable
private fun SummaryCard(title: String, value: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(value, style = MaterialTheme.typography.headlineSmall)
        }
    }
}
