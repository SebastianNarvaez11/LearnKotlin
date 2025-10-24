package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components.AddExpenseDialog
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components.AddWalletDialog
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components.EditExpenseDialog
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components.EditWalletDialog
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components.ExpensesList
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components.SelectWalletDialog
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components.TotalAvailable
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components.WalletsList
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.viewmodel.ExpenseViewModel
import com.sebastiannarvaez.learnjetpackcompose.LayoutContainer
import com.sebastiannarvaez.learnjetpackcompose.ui.theme.LearnJetpackComposeTheme
import androidx.lifecycle.viewmodel.compose.viewModel

fun showToastBlockActionExpense(context: Context) {
    Toast.makeText(
        context, "Primero desmarca el gasto como no pagado", Toast.LENGTH_LONG
    ).show()
}

@Composable
fun ExpensesHomeScreen(viewModel: ExpenseViewModel = viewModel()) {
    val context = LocalContext.current

    Column(Modifier.fillMaxSize()) {
        TotalAvailable(
            totalAvailable = viewModel.totalIncome,
            projectedBalance = viewModel.totalIncome - (viewModel.totalUnpaidFixedExpenses + viewModel.totalUnpaidVariableExpenses),
            totalExpenses = viewModel.totalExpenses
        )

        Text(
            "Billeteras:", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        WalletsList(
            wallets = viewModel.wallets,
            onPressAdd = { viewModel.toggleShowAddWalletDialog() }) { pressedWallet ->
            viewModel.onSelectWallet(pressedWallet)
        }

        HorizontalDivider(Modifier.padding(vertical = 16.dp))

        ExpensesList(
            expenses = viewModel.fixedExpenses,
            totalExpensesAmount = viewModel.totalFixedExpenses,
            totalUnpaidExpensesAmount = viewModel.totalUnpaidFixedExpenses,
            title = "Gastos fijos:",
            onPressExpense = { viewModel.onSelectExpenseForEdit(it) },
            onPressAdd = { viewModel.toggleShowAddExpenseDialog() },
            onToggleExpense = { expense, value ->
                viewModel.toggleExpenseCheckbox(
                    expense, value
                )
            },
            modifier = Modifier.weight(1f)
        )

        HorizontalDivider(Modifier.padding(vertical = 16.dp))

        ExpensesList(
            expenses = viewModel.variableExpenses,
            totalExpensesAmount = viewModel.totalVariableExpenses,
            totalUnpaidExpensesAmount = viewModel.totalUnpaidVariableExpenses,
            title = "Gastos variables:",
            showAddButton = false,
            onPressExpense = { viewModel.onSelectExpenseForEdit(it) },
            onPressAdd = { viewModel.toggleShowAddExpenseDialog() },
            onToggleExpense = { expense, value ->
                viewModel.toggleExpenseCheckbox(
                    expense, value
                )
            },
            modifier = Modifier.weight(1f)
        )
    }

    viewModel.selectedWallet?.let {
        EditWalletDialog(
            it,
            onDismissRequest = { viewModel.onSelectWallet(null) },
            onRemoveWallet = { walletToRemove -> viewModel.deleteWallet(walletToRemove) }) { updatedWallet ->
            viewModel.updateWallet(updatedWallet)
        }
    }

    if (viewModel.showAddWalletDialog) {
        AddWalletDialog(
            onDismissRequest = { viewModel.toggleShowAddWalletDialog() }) { newWallet ->
            viewModel.addWallet(newWallet)
        }
    }

    viewModel.selectedExpenseForEdit?.let {
        EditExpenseDialog(
            it,
            onDismissRequest = { viewModel.onSelectExpenseForEdit(null) },
            onRemoveExpense = { expenseToRemove ->
                if (expenseToRemove.isPaid) {
                    showToastBlockActionExpense(context)
                } else {
                    viewModel.deleteExpense(expenseToRemove)
                }
            }) { updatedExpense ->
            viewModel.updateExpense(updatedExpense)
        }
    }

    if (viewModel.showAddExpenseDialog) {
        AddExpenseDialog(
            onDismissRequest = { viewModel.toggleShowAddExpenseDialog() }) { newExpense ->
            viewModel.addExpense(newExpense)
        }
    }

    viewModel.selectedExpenseForPayment?.let {
        SelectWalletDialog(
            wallets = viewModel.wallets,
            selectedExpense = it,
            onDismissRequest = { viewModel.onSelectExpenseForPayment(null) },
            onUpdateExpense = { updatedExpense ->
                viewModel.updateExpense(updatedExpense)
            },
            onUpdateWallet = { updatedWallet ->
                viewModel.updateWallet(updatedWallet)
            })
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ExpensesHomeScreenPreview() {
    LearnJetpackComposeTheme {
        LayoutContainer {
            ExpensesHomeScreen()
        }
    }
}