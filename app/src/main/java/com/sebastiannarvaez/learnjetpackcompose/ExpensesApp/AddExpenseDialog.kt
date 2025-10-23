package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.sebastiannarvaez.learnjetpackcompose.TodoApp.CustomTextInput

@Composable
fun AddExpenseDialog(
    onDismissRequest: () -> Unit,
    onAddExpense: (newExpense: Expense) -> Unit,
) {
    var title by remember { mutableStateOf("") }
    var amount by remember { mutableDoubleStateOf(0.0) }
    var isFixed by remember { mutableStateOf(false) }
    var category by remember { mutableStateOf(ExpenseCategory.OTHER) }

    val isFormValid by remember {
        derivedStateOf { title.isNotEmpty() && (amount > 0.0) }
    }

    Dialog(onDismissRequest = { onDismissRequest() }) {
        Card {
            Column(
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp)
            ) {
                Text("Registrar gasto:", color = MaterialTheme.colorScheme.onBackground)

                CustomTextInput(title, "Add item") { value ->
                    title = value
                }

                CustomTextInput(amount.toString(), "Add item") { value ->
                    amount = value.toDoubleOrNull() ?: amount
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Gasto fijo:", color = MaterialTheme.colorScheme.onBackground)

                    Checkbox(checked = isFixed, onCheckedChange = { isFixed = it })
                }

                Text("Categoria:", color = MaterialTheme.colorScheme.onBackground)

                CategoryList(selectedCategory = category) { category = it }

                Button(
                    onClick = {
                        val newExpense =
                            Expense(
                                title = title,
                                amount = amount,
                                isFixed = isFixed,
                                category = category
                            )
                        onAddExpense(newExpense)
                        onDismissRequest()

                    },
                    enabled = isFormValid,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add")
                }
            }
        }
    }
}
