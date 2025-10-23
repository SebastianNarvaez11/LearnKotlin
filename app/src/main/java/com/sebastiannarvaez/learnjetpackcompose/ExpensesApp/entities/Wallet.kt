package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities

import java.util.UUID

data class Wallet(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    var amount: Double
)
