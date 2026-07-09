package com.example.budgetplanner.ui.screens.transactions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import java.text.DecimalFormat

@Composable
fun TransactionFormDialog(
    transaction: Transaction?,
    onDismiss: () -> Unit,
    onSave: (Transaction) -> Unit
) {
    var title by remember(transaction?.id) { mutableStateOf(transaction?.title.orEmpty()) }
    var amount by remember(transaction?.id) { mutableStateOf(transaction?.amount?.toString().orEmpty()) }
    var category by remember(transaction?.id) { mutableStateOf(transaction?.category.orEmpty()) }
    var notes by remember(transaction?.id) { mutableStateOf(transaction?.notes.orEmpty()) }
    var type by remember(transaction?.id) { mutableStateOf(transaction?.type ?: TransactionType.EXPENSE) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (transaction == null) "Add Transaction" else "Edit Transaction") },
        text = {
            Column {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Title") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = amount,
                    onValueChange = { amount = it },
                    label = { Text("Amount") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = category,
                    onValueChange = { category = it },
                    label = { Text("Category") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                OutlinedTextField(
                    value = notes,
                    onValueChange = { notes = it },
                    label = { Text("Notes") },
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp)
                )
                Button(onClick = {
                    type = if (type == TransactionType.EXPENSE) TransactionType.INCOME else TransactionType.EXPENSE
                }) {
                    Text("Type: ${type.name}")
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val parsedAmount = amount.toDoubleOrNull() ?: 0.0
                onSave(
                    Transaction(
                        id = transaction?.id ?: 0L,
                        title = title.trim(),
                        amount = parsedAmount,
                        type = type,
                        category = category.trim(),
                        date = transaction?.date ?: System.currentTimeMillis(),
                        notes = notes.takeIf { it.isNotBlank() },
                        createdAt = transaction?.createdAt ?: System.currentTimeMillis()
                    )
                )
            }) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
