package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp

data class Wallet(
    val id: String = java.util.UUID.randomUUID().toString(),
    val title: String,
    var amount: Double
)
