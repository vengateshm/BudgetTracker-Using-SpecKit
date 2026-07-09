package com.example.budgetplanner.ui.screens.reports

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.budgetplanner.ui.navigation.Screen

@Composable
fun ReportsScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Reports", style = MaterialTheme.typography.headlineMedium)
        Text(text = "Monthly reports placeholder.", modifier = Modifier.padding(top = 8.dp))
        Button(onClick = { navController.navigate(Screen.Settings.route) }, modifier = Modifier.padding(top = 16.dp)) {
            Text(text = "Open Settings")
        }
    }
}
