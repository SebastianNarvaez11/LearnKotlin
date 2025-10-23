package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Expense
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.showToastBlockActionExpense
import com.sebastiannarvaez.learnjetpackcompose.TodoApp.CustomTextInput

@Composable
fun EditExpenseDialog(
    selectedExpense: Expense,
    onDismissRequest: () -> Unit,
    onRemoveExpense: (expenseToRemove: Expense) -> Unit,
    onUpdateExpense: (updatedExpense: Expense) -> Unit,
) {
    val context = LocalContext.current

    var title by remember(selectedExpense.id) { mutableStateOf(selectedExpense.title) }
    var amount by remember(selectedExpense.id) { mutableDoubleStateOf(selectedExpense.amount) }
    var isFixed by remember(selectedExpense.id) { mutableStateOf(selectedExpense.isFixed) }
    var category by remember { mutableStateOf(selectedExpense.category) }

    val isFormValid by remember {
        derivedStateOf { title.isNotEmpty() && amount > 0.0 }
    }


    Dialog(onDismissRequest = { onDismissRequest() }) {
        Card() {
            Column(
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp)
            ) {
                Text("Edit task", color = MaterialTheme.colorScheme.onBackground)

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
                        if (selectedExpense.isPaid) {
                            showToastBlockActionExpense(context)
                        } else {
                            val updatedExpense =
                                selectedExpense.copy(
                                    title = title,
                                    amount = amount,
                                    isFixed = isFixed,
                                    category = category
                                )
                            onUpdateExpense(updatedExpense)
                        }
                        onDismissRequest()
                    },
                    enabled = isFormValid,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update")
                }

                Button(onClick = {
                    onRemoveExpense(selectedExpense)
                    onDismissRequest()
                }) {
                    Text("Delete")
                }
            }
        }
    }
}
