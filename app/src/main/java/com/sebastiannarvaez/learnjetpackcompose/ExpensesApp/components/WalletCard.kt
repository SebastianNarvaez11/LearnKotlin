package com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.entities.Wallet
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.toCurrency

@Composable
fun WalletCard(wallet: Wallet, onPress: (wallet: Wallet) -> Unit) {
    Column(
        Modifier
            .shadow(10.dp, RoundedCornerShape(10.dp))
            .clickable {
                onPress(wallet)
            }
            .background(MaterialTheme.colorScheme.surface)
            .padding(vertical = 4.dp, horizontal = 16.dp)


    ) {
        Text(wallet.title, fontSize = 12.sp)
        Text(wallet.amount.toCurrency(), fontWeight = FontWeight.SemiBold)
    }
}