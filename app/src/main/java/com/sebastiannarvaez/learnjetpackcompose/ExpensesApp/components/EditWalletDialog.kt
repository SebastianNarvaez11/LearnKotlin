package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableDoubleStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Wallet
import com.sebastiannarvaez.learnjetpackcompose.TodoApp.CustomTextInput

@Composable
fun EditWalletDialog(
    selectedWallet: Wallet,
    onDismissRequest: () -> Unit,
    onRemoveWallet: (walletToRemove: Wallet) -> Unit,
    onUpdateWallet: (updatedWallet: Wallet) -> Unit,
) {
    var title by remember(selectedWallet.id) { mutableStateOf(selectedWallet.title) }
    var amount by remember(selectedWallet.id) { mutableDoubleStateOf(selectedWallet.amount) }

    val isFormValid by remember {
        derivedStateOf { title.isNotEmpty() && amount >= 0.0 }
    }

    Dialog(onDismissRequest = { onDismissRequest() }) {
        Card {
            Column(
                Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.background)
                    .padding(16.dp)
            ) {
                Text("Edit wallet", color = MaterialTheme.colorScheme.onBackground)

                CustomTextInput(title, "Add item") { value ->
                    title = value
                }

                CustomTextInput(amount.toString(), "Add item") { value ->
                    amount = value.toDoubleOrNull() ?: amount
                }

                Button(
                    onClick = {
                        val updatedWallet = selectedWallet.copy(title = title, amount = amount)
                        onUpdateWallet(updatedWallet)
                        onDismissRequest()
                    },
                    enabled = isFormValid,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Update")
                }

                Button(onClick = {
                    onRemoveWallet(selectedWallet)
                    onDismissRequest()
                }) {
                    Text("Delete")
                }
            }
        }
    }
}
