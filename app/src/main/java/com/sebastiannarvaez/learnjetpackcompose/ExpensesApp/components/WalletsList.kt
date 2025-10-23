package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Wallet

@Composable
fun WalletsList(
    wallets: List<Wallet>,
    onPressAdd: () -> Unit,
    onPressWallet: (wallet: Wallet) -> Unit
) {
    LazyRow(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        contentPadding = PaddingValues(horizontal = 10.dp)
    ) {
        item {
            IconButton(onClick = { onPressAdd() }) {
                Icon(
                    Icons.Default.AddCircle,
                    contentDescription = "Add wallet",
                    modifier = Modifier.size(35.dp)
                )
            }
        }

        items(wallets, key = { it.id }) { it ->
            WalletCard(it) { it -> onPressWallet(it) }
        }
    }
}