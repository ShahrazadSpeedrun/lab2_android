package com.example.expenses.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import com.example.expenses.model.Expense
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

class ExpenseViewModel : ViewModel() {

    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    val expenses: StateFlow<List<Expense>> = _expenses

    private val _showDialogFor = MutableStateFlow<Int?>(null)
    val showDialogFor: StateFlow<Int?> = _showDialogFor

    val totalAmount: StateFlow<Double> =
        _expenses
            .map { list -> list.sumOf { it.amount } }
            .stateIn(
                scope = CoroutineScope(Dispatchers.Main),
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = 0.0
            )

    private var nextId = 0

    fun addExpense(title: String, amount: Double) {
        val newExpense = Expense(nextId++, title, amount)
        _expenses.value = _expenses.value + newExpense
    }

    fun requestDelete(id: Int) {
        _showDialogFor.value = id
    }

    fun confirmDelete() {
        val id = _showDialogFor.value
        if (id != null) {
            _expenses.value = _expenses.value.filter { it.id != id }
        }
        _showDialogFor.value = null
    }

    fun dismissDialog() {
        _showDialogFor.value = null
    }
}