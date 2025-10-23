package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.ExpenseCategory

@Composable
fun CategoryList(
    selectedCategory: ExpenseCategory,
    onCategoryPress: (pressedCategory: ExpenseCategory) -> Unit
) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        items(ExpenseCategory.entries, key = { it }) { it ->
            Button(
                onClick = { onCategoryPress(it) },
                colors = ButtonColors(
                    containerColor = if (selectedCategory == it) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onBackground,
                    disabledContainerColor = MaterialTheme.colorScheme.surface,
                    disabledContentColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Text(text = it.icon + " " + it.displayName)
            }
        }
    }
}