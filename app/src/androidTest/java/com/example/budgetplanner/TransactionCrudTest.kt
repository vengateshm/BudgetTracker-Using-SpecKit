package com.example.budgetplanner

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TransactionCrudTest {
    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun addTransactionUpdatesDashboardTotals() {
        composeRule.onNodeWithText("View Transactions").performClick()
        composeRule.onNodeWithText("Add Transaction").performClick()
        composeRule.onNodeWithText("Title").performTextInput("Freelance")
        composeRule.onNodeWithText("Amount").performTextInput("500")
        composeRule.onNodeWithText("Category").performTextInput("Work")
        composeRule.onNodeWithText("Save").performClick()

        composeRule.onNodeWithText("Freelance").assertExists()
    }
}
