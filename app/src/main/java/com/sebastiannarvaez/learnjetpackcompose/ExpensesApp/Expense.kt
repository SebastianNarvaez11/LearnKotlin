package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp

data class Expense(
    val id: String = java.util.UUID.randomUUID().toString(),
    val title: String,
    val amount: Double,
    val isFixed: Boolean = false,
    val isPaid: Boolean = false,
    val walletId: String? = null, //id de la wallet de donde salio el dinero
    val category: ExpenseCategory
)
