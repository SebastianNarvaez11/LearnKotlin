package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.viewmodel

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.ExpenseCategory
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Expense
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Wallet

class ExpenseViewModel : ViewModel() {
    private var _wallets = mutableStateListOf(
        Wallet(title = "Nequi", amount = 0.0),
        Wallet(title = "Efectivo", amount = 20000.0),
        Wallet(title = "Nu", amount = 1066798.0),
        Wallet(title = "Banco Bogota", amount = 146283.0),
        Wallet(title = "Dolar App", amount = 29206030.0),
        Wallet(title = "Inverciones", amount = 960148.0),
    )

    val wallets: List<Wallet> get() = _wallets

    private var _expenses =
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

    val expenses: List<Expense> get() = _expenses

    val totalIncome by derivedStateOf { wallets.sumOf { it.amount } }
    val totalExpenses by derivedStateOf { expenses.sumOf { it.amount } }

    val fixedExpenses by derivedStateOf { expenses.filter { it.isFixed } }
    val totalFixedExpenses by derivedStateOf { expenses.filter { it.isFixed }.sumOf { it.amount } }
    val totalUnpaidFixedExpenses by derivedStateOf {
        expenses.filter { !it.isPaid && it.isFixed }.sumOf { it.amount }
    }

    val variableExpenses by derivedStateOf { expenses.filter { !it.isFixed } }
    val totalVariableExpenses by derivedStateOf {
        expenses.filter { !it.isFixed }.sumOf { it.amount }
    }
    val totalUnpaidVariableExpenses by derivedStateOf {
        expenses.filter { !it.isPaid && !it.isFixed }.sumOf { it.amount }
    }

    private var _selectedWallet by mutableStateOf<Wallet?>(null)
    private var _selectedExpenseForEdit by mutableStateOf<Expense?>(null)
    private var _selectedExpenseForPayment by mutableStateOf<Expense?>(null)

    val selectedWallet: Wallet? get() = _selectedWallet
    val selectedExpenseForEdit: Expense? get() = _selectedExpenseForEdit
    val selectedExpenseForPayment: Expense? get() = _selectedExpenseForPayment

    private var _showAddWalletDialog by mutableStateOf(false)
    private var _showAddExpenseDialog by mutableStateOf(false)

    val showAddWalletDialog: Boolean get() = _showAddWalletDialog
    val showAddExpenseDialog: Boolean get() = _showAddExpenseDialog

    fun toggleShowAddWalletDialog() {
        _showAddWalletDialog = !_showAddWalletDialog
    }

    fun toggleShowAddExpenseDialog() {
        _showAddExpenseDialog = !_showAddExpenseDialog
    }

    fun onSelectWallet(wallet: Wallet?) {
        _selectedWallet = wallet
    }

    fun onSelectExpenseForEdit(expense: Expense?) {
        _selectedExpenseForEdit = expense
    }

    fun onSelectExpenseForPayment(expense: Expense?) {
        _selectedExpenseForPayment = expense
    }

    //    WALLETS
    fun updateWallet(updatedWallet: Wallet) {
        val index = wallets.indexOfFirst { it -> it.id == updatedWallet.id }
        if (index != -1) {
            _wallets[index] = updatedWallet
        }
    }

    fun addWallet(newWallet: Wallet) {
        _wallets.add(0, newWallet)
    }

    fun deleteWallet(walletToRemove: Wallet) {
        _wallets.remove(walletToRemove)
    }

    //    EXPENSES
    fun addExpense(expense: Expense) {
        _expenses.add(0, expense)
    }

    fun updateExpense(updatedExpense: Expense) {
        val index = expenses.indexOfFirst { it -> it.id == updatedExpense.id }
        if (index != -1) {
            _expenses[index] = updatedExpense
        }
    }

    fun deleteExpense(expenseToRemove: Expense) {
        _expenses.remove(expenseToRemove)
    }

    fun toggleExpenseCheckbox(updatedExpense: Expense, value: Boolean) {
        if (value) {
            _selectedExpenseForPayment = updatedExpense
        } else {
            if (updatedExpense.walletId != null) {
                val walletIndex =
                    _wallets.indexOfFirst { it.id == updatedExpense.walletId }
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
}