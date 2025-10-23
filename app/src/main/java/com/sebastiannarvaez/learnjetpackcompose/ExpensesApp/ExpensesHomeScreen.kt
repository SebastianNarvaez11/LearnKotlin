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
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Expense
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Wallet
import com.sebastiannarvaez.learnjetpackcompose.LayoutContainer
import com.sebastiannarvaez.learnjetpackcompose.ui.theme.LearnJetpackComposeTheme

fun showToastBlockActionExpense(context: Context) {
    Toast.makeText(
        context,
        "Primero desmarca el gasto como no pagado",
        Toast.LENGTH_LONG
    ).show()
}

@Composable
fun ExpensesHomeScreen() {
    val context = LocalContext.current

    val wallets = remember {
        mutableStateListOf(
            Wallet(title = "Nequi", amount = 0.0),
            Wallet(title = "Efectivo", amount = 20000.0),
            Wallet(title = "Nu", amount = 1066798.0),
            Wallet(title = "Banco Bogota", amount = 146283.0),
            Wallet(title = "Dolar App", amount = 29206030.0),
            Wallet(title = "Inverciones", amount = 960148.0),
        )
    }

    val expenses = remember {
        mutableStateListOf(
            Expense(
                title = "Mercado",
                amount = 200000.0,
                isFixed = true,
                category = ExpenseCategory.GROCERY_SHOP
            ),
            Expense(
                title = "Servicios",
                amount = 145000.0,
                isFixed = true,
                category = ExpenseCategory.SERVICES
            ),
            Expense(
                title = "Gym",
                amount = 60000.0,
                isFixed = true,
                category = ExpenseCategory.GYM
            ),
            Expense(
                title = "Peluqueria",
                amount = 25000.0,
                isFixed = true,
                category = ExpenseCategory.BARBER
            ),
            Expense(
                title = "Salidas",
                amount = 100000.0,
                isFixed = true,
                category = ExpenseCategory.OUTINGS
            ),
            Expense(
                title = "intercomunicadores",
                amount = 800000.0,
                isFixed = true,
                category = ExpenseCategory.SELF_TREATS
            ),
        )
    }

    val totalIncome by remember { derivedStateOf { wallets.sumOf { it.amount } } }
    val totalExpenses by remember { derivedStateOf { expenses.sumOf { it.amount } } }

    val fixedExpenses by remember { derivedStateOf { expenses.filter { it.isFixed } } }
    val totalFixedExpenses by remember {
        derivedStateOf {
            expenses.filter { it.isFixed }.sumOf { it.amount }
        }
    }
    val totalUnpaidFixedExpenses by remember {
        derivedStateOf {
            expenses.filter { !it.isPaid && it.isFixed }.sumOf { it.amount }
        }
    }

    val variableExpenses by remember { derivedStateOf { expenses.filter { !it.isFixed } } }
    val totalVariableExpenses by remember {
        derivedStateOf {
            expenses.filter { !it.isFixed }.sumOf { it.amount }
        }
    }
    val totalUnpaidVariableExpenses by remember {
        derivedStateOf {
            expenses.filter { !it.isPaid && !it.isFixed }.sumOf { it.amount }
        }
    }

    var selectedWallet by remember { mutableStateOf<Wallet?>(null) }
    var selectedExpenseForEdit by remember { mutableStateOf<Expense?>(null) }
    var selectedExpenseForPayment by remember { mutableStateOf<Expense?>(null) }

    var showAddWalletDialog by remember { mutableStateOf(false) }
    var showAddExpenseDialog by remember { mutableStateOf(false) }


    fun updateWallet(updatedWallet: Wallet) {
        val index = wallets.indexOfFirst { it -> it.id == updatedWallet.id }
        if (index != -1) {
            wallets[index] = updatedWallet
        }
    }

    fun addWallet(newWallet: Wallet) {
        wallets.add(0, newWallet)
    }

    fun deleteWallet(walletToRemove: Wallet) {
        wallets.remove(walletToRemove)
    }

    fun addExpense(expense: Expense) {
        expenses.add(0, expense)
    }

    fun updateExpense(updatedExpense: Expense) {
        val index = expenses.indexOfFirst { it -> it.id == updatedExpense.id }
        if (index != -1) {
            expenses[index] = updatedExpense
        }
    }

    fun deleteExpense(expenseToRemove: Expense) {
        if (expenseToRemove.isPaid) {
            showToastBlockActionExpense(context)
        } else {
            expenses.remove(expenseToRemove)
        }
    }

    fun toggleExpenseCheckbox(updatedExpense: Expense, value: Boolean) {
        if (value) {
            selectedExpenseForPayment = updatedExpense
        } else {
            if (updatedExpense.walletId != null) {
                val walletIndex = wallets.indexOfFirst { it.id == updatedExpense.walletId }
                if (walletIndex != -1) {
                    //devolver dinero a la wallet si existe
                    val wallet = wallets[walletIndex]
                    val updatedWallet = wallet.copy(amount = wallet.amount + updatedExpense.amount)
                    updateWallet(updatedWallet)
                }

                //resetear el walletId del gasto
                val updatedExpenseResetWallet = updatedExpense.copy(walletId = null)
                updateExpense(updatedExpenseResetWallet)
            }
        }
    }

    Box(Modifier.fillMaxSize()) { // TODO: quitar el box
        Column(Modifier.fillMaxSize()) {
            TotalAvailable(
                totalAvailable = totalIncome,
                projectedBalance = totalIncome - (totalUnpaidFixedExpenses + totalUnpaidVariableExpenses),
                totalExpenses = totalExpenses
            )

            Text(
                "Billeteras:",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            WalletsList(
                wallets = wallets,
                onPressAdd = { showAddWalletDialog = true }) { pressedWallet ->
                selectedWallet = pressedWallet
            }

            HorizontalDivider(Modifier.padding(vertical = 16.dp))

            ExpensesList(
                expenses = fixedExpenses,
                totalExpensesAmount = totalFixedExpenses,
                totalUnpaidExpensesAmount = totalUnpaidFixedExpenses,
                title = "Gastos fijos:",
                onPressExpense = { selectedExpenseForEdit = it },
                onPressAdd = { showAddExpenseDialog = true },
                onToggleExpense = ::toggleExpenseCheckbox,
                modifier = Modifier.weight(1f)
            )

            HorizontalDivider(Modifier.padding(vertical = 16.dp))

            ExpensesList(
                expenses = variableExpenses,
                totalExpensesAmount = totalVariableExpenses,
                totalUnpaidExpensesAmount = totalUnpaidVariableExpenses,
                title = "Gastos variables:",
                showAddButton = false,
                onPressExpense = { selectedExpenseForEdit = it },
                onPressAdd = { showAddExpenseDialog = true },
                onToggleExpense = ::toggleExpenseCheckbox,
                modifier = Modifier.weight(1f)
            )
        }

        selectedWallet?.let {
            EditWalletDialog(
                it,
                onDismissRequest = { selectedWallet = null },
                onRemoveWallet = { walletToRemove -> deleteWallet(walletToRemove) }
            ) { updatedWallet ->
                updateWallet(updatedWallet)
            }
        }

        if (showAddWalletDialog) {
            AddWalletDialog(onDismissRequest = { showAddWalletDialog = false }) { newWallet ->
                addWallet(newWallet)
            }
        }

        selectedExpenseForEdit?.let {
            EditExpenseDialog(
                it,
                onDismissRequest = { selectedExpenseForEdit = null },
                onRemoveExpense = { expense -> deleteExpense(expenseToRemove = expense) }) { updatedExpense ->
                updateExpense(updatedExpense)
            }
        }

        if (showAddExpenseDialog) {
            AddExpenseDialog(onDismissRequest = { showAddExpenseDialog = false }) { newExpense ->
                addExpense(newExpense)
            }
        }

        selectedExpenseForPayment?.let {
            SelectWalletDialog(
                wallets = wallets,
                selectedExpense = it,
                onDismissRequest = { selectedExpenseForPayment = null },
                onUpdateExpense = { updatedExpense ->
                    updateExpense(updatedExpense)
                },
                onUpdateWallet = { updatedWallet ->
                    updateWallet(updatedWallet)
                })
        }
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