package com.example.budgetplanner.ui.screens.reports

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import com.example.budgetplanner.ui.viewmodel.ReportsViewModel
import com.example.budgetplanner.ui.viewmodel.SettingsViewModel

@Composable
fun ReportsScreen(
    navController: NavController,
    viewModel: ReportsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    val settingsViewModel: SettingsViewModel = hiltViewModel()
    val settingsState by settingsViewModel.uiState.collectAsState()
    val currencyCode = settingsState.currencyCode.takeIf { it.isNotBlank() } ?: "USD"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Reports", style = MaterialTheme.typography.headlineMedium)

        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Monthly Income", style = MaterialTheme.typography.titleMedium)
                            Text(CurrencyFormatter.format(state.incomeTotal, currencyCode))
                        }
                    }
                }
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Monthly Expense", style = MaterialTheme.typography.titleMedium)
                            Text(CurrencyFormatter.format(state.expenseTotal, currencyCode))
                        }
                    }
                }
                item {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text("Expense by Category", style = MaterialTheme.typography.titleMedium)
                            Text("Food • ${CurrencyFormatter.format(91.0, currencyCode)}")
                        }
                    }
                }
            }
        }

        OutlinedButton(
            onClick = { navController.navigate(Screen.Settings.route) },
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "Open settings" }
        ) {
            Text("Open Settings")
        }
    }
}
