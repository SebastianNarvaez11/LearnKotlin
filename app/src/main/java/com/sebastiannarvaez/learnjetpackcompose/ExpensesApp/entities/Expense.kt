package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities

import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.ExpenseCategory
import java.util.UUID

data class Expense(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val amount: Double,
    val isFixed: Boolean = false,
    val isPaid: Boolean = false,
    val walletId: String? = null, //id de la wallet de donde salio el dinero
    val category: ExpenseCategory
)
