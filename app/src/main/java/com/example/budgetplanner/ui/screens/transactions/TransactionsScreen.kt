package com.example.budgetplanner.ui.screens.transactions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.budgetplanner.ui.navigation.Screen
import com.example.budgetplanner.ui.viewmodel.TransactionsViewModel

@Composable
fun TransactionsScreen(
    navController: NavController,
    viewModel: TransactionsViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()
    var selectedTransaction by remember { mutableStateOf<com.example.budgetplanner.domain.model.Transaction?>(null) }
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Transactions", style = MaterialTheme.typography.headlineMedium)

        Button(
            onClick = { showDialog = true },
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "Add a transaction" }
        ) {
            Text("Add Transaction")
        }

        if (state.isLoading) {
            CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
        } else if (state.transactions.isEmpty()) {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text("No transactions yet")
                    Text("Your transaction history will appear here.")
                }
            }
        } else {
            LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                items(state.transactions) { transaction ->
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(16.dp)) {
                            Text(transaction.title, style = MaterialTheme.typography.titleMedium)
                            Text("${transaction.type.name} • ${transaction.category}")
                            Text("${transaction.amount}")
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 8.dp)) {
                                OutlinedButton(onClick = {
                                    selectedTransaction = transaction
                                    showDialog = true
                                }) {
                                    Text("Edit")
                                }
                                OutlinedButton(onClick = { viewModel.deleteTransaction(transaction.id) }) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }
        }

        OutlinedButton(
            onClick = { navController.navigate(Screen.Reports.route) },
            modifier = Modifier
                .fillMaxWidth()
                .semantics { contentDescription = "View reports" }
        ) {
            Text("View Reports")
        }
    }

    if (showDialog) {
        TransactionFormDialog(
            transaction = selectedTransaction,
            onDismiss = {
                showDialog = false
                selectedTransaction = null
            },
            onSave = { transaction ->
                viewModel.createOrUpdateTransaction(transaction)
                showDialog = false
                selectedTransaction = null
            }
        )
    }
}
