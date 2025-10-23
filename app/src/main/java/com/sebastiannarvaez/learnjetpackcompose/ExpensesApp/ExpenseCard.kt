package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sebastiannarvaez.learnjetpackcompose.TodoApp.Task
import com.sebastiannarvaez.learnjetpackcompose.ui.theme.LearnJetpackComposeTheme

@Composable
fun ExpenseCard(
    expense: Expense,
    onCheckBoxPress: (expense: Expense, checkedValue: Boolean) -> Unit,
    onPress: (expense: Expense) -> Unit
) {
    Row(
        Modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(5.dp))
            .background(MaterialTheme.colorScheme.onSurface)
            .clickable {
                onPress(expense)
            }
            .padding(vertical = 12.dp)
            .padding(end = 16.dp)
            .then(
                if (expense.isPaid) Modifier.alpha(0.5f)
                else Modifier.alpha(1f)
            ),

        verticalAlignment = Alignment.CenterVertically
    ) {
        Checkbox(
            expense.isPaid,
            onCheckedChange = { it ->
                val updatedExpense = expense.copy(isPaid = it)
                onCheckBoxPress(updatedExpense, it)
            })

        Column {
            Text(
                expense.title,
                fontWeight = FontWeight.Light,
                fontSize = 12.sp,
                textDecoration = if (expense.isPaid) TextDecoration.LineThrough else TextDecoration.None
            )

            Text(
                expense.amount.toCurrency(),
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
                textDecoration = if (expense.isPaid) TextDecoration.LineThrough else TextDecoration.None
            )
        }

        Spacer(Modifier.weight(1f))

        Text(expense.category.icon, fontSize = 20.sp)
    }
}

@Preview()
@Composable
private fun TaskCardPreview() {
    LearnJetpackComposeTheme() {
        ExpenseCard(
            Expense(title = "Comida", amount = 4500.0, category = ExpenseCategory.OTHER),
            onCheckBoxPress = {} as (Expense, Boolean) -> Unit,
            onPress = {})
    }
}