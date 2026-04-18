package com.example.expenses.ui

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.expenses.model.Expense

@Composable
fun ExpenseCard(
    expense: Expense,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
    ) {
        ListItem(
            headlineContent = { Text(expense.title) },
            supportingContent = { Text("Сума: ${expense.amount}") }
        )
    }
}