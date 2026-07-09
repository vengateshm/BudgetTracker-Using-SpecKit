package com.example.budgetplanner.ui.compose

import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.budgetplanner.ui.screens.transactions.TransactionFormDialog
import com.example.budgetplanner.domain.model.Transaction
import com.example.budgetplanner.domain.model.TransactionType
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

@RunWith(AndroidJUnit4::class)
@Config(sdk = [28])
class TransactionFlowTest {
    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun transactionFormCanBeCompletedAndSaved() {
        var savedTransaction: Transaction? = null

        composeRule.setContent {
            TransactionFormDialog(
                transaction = null,
                onDismiss = {},
                onSave = { savedTransaction = it }
            )
        }

        composeRule.onNodeWithText("Title").performTextInput("Freelance")
        composeRule.onNodeWithText("Amount").performTextInput("500")
        composeRule.onNodeWithText("Category").performTextInput("Work")
        composeRule.onNodeWithText("Save").performClick()

        assert(savedTransaction?.title == "Freelance")
        assert(savedTransaction?.amount == 500.0)
        assert(savedTransaction?.category == "Work")
    }
}
