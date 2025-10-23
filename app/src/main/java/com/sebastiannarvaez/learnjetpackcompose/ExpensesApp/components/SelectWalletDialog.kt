package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Expense
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Wallet

@Composable
fun SelectWalletDialog(
    wallets: List<Wallet>,
    selectedExpense: Expense,
    onDismissRequest: () -> Unit,
    onUpdateExpense: (updatedExpense: Expense) -> Unit,
    onUpdateWallet: (updatedWallet: Wallet) -> Unit
) {

    val filterAvailableWallets by remember {
        derivedStateOf { wallets.filter { it.amount >= selectedExpense.amount } }
    }

    Dialog(onDismissRequest = { onDismissRequest() }) {
        Column(
            Modifier
                .padding(horizontal = 24.dp)
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.background)
                .padding(16.dp)
        ) {
            Text("De que billetera salio el dinero?")

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(filterAvailableWallets, key = { it.id }) { wallet ->
                    WalletCard(wallet) { pressedWallet ->
                        val updatedExpense = selectedExpense.copy(walletId = pressedWallet.id)
                        val updatedWallet =
                            pressedWallet.copy(amount = pressedWallet.amount - updatedExpense.amount)
                        onUpdateExpense(updatedExpense)
                        onUpdateWallet(updatedWallet)
                        onDismissRequest()
                    }
                }
            }
        }
    }
}
