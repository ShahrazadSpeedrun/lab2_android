package com.example.expenses.ui


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.expenses.viewmodel.ExpenseViewModel

@Composable
fun ExpenseScreen(vm: ExpenseViewModel = viewModel()) {

    val expenses by vm.expenses.collectAsState()
    val total by vm.totalAmount.collectAsState(initial = 0.0)
    val dialogId by vm.showDialogFor.collectAsState()

    var title by remember { mutableStateOf("") }
    var amountText by remember { mutableStateOf("") }

    val amount = amountText.toDoubleOrNull()
    val isValid = title.isNotBlank() && amount != null && amount > 0

    Column(modifier = Modifier.padding(16.dp)) {

        Text(
            text = "Загальна сума: $total",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Назва витрати") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = amountText,
            onValueChange = { amountText = it },
            label = { Text("Сума") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                vm.addExpense(title, amount!!)
                title = ""
                amountText = ""
            },
            enabled = isValid
        ) {
            Text("Додати")
        }

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(expenses) { expense ->
                ExpenseCard(
                    expense = expense,
                    onClick = { vm.requestDelete(expense.id) }
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }

    if (dialogId != null) {
        AlertDialog(
            onDismissRequest = { vm.dismissDialog() },
            confirmButton = {
                TextButton(onClick = { vm.confirmDelete() }) {
                    Text("Видалити")
                }
            },
            dismissButton = {
                TextButton(onClick = { vm.dismissDialog() }) {
                    Text("Скасувати")
                }
            },
            title = { Text("Підтвердження") },
            text = { Text("Видалити витрату?") }
        )
    }
}