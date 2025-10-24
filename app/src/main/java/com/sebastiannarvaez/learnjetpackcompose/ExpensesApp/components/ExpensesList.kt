package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Expense
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.toCurrency

@Composable
fun ExpensesList(
    expenses: List<Expense>,
    totalExpensesAmount: Double,
    totalUnpaidExpensesAmount: Double,
    title: String,
    modifier: Modifier = Modifier,
    showAddButton: Boolean = true,
    onPressAdd: () -> Unit,
    onPressExpense: (expense: Expense) -> Unit,
    onToggleExpense: (expense: Expense, value: Boolean) -> Unit
) {
    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = title,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Spacer(Modifier.weight(1f))

            if (showAddButton) {
                IconButton(onClick = { onPressAdd() }) {
                    Icon(
                        Icons.Default.AddCircle,
                        contentDescription = "Add expense",
                        modifier = Modifier.size(35.dp)
                    )
                }
            }
        }

        Row {
            Text(
                "Total: ${totalExpensesAmount.toCurrency()}",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )

            Spacer(Modifier.weight(1f))

            Text(
                "Por pagar: ${totalUnpaidExpensesAmount.toCurrency()}",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(10.dp),
            contentPadding = PaddingValues(vertical = 6.dp),
        ) {
            items(expenses, key = { it.id }) { it ->
                ExpenseCard(
                    it,
                    onCheckBoxPress = { expense, value ->
                        onToggleExpense(
                            expense,
                            value
                        )
                    }) {
                    onPressExpense(it)
                }
            }
        }


    }
}