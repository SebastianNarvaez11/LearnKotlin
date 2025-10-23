package com.sebastiannarvaez.learnjetpackcompose.RetrofitApp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.sebastiannarvaez.learnjetpackcompose.RetrofitApp.entities.User
import com.sebastiannarvaez.learnjetpackcompose.TodoApp.CustomTextInput

@Composable
fun LoginForm(onSend: (user: User) -> Unit) {
    var email by remember { mutableStateOf("eve.holt@reqres.in") }
    var password by remember { mutableStateOf("cityslicka") }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        CustomTextInput(text = email, onTextChange = { email = it }, placeholder = "Email")

        CustomTextInput(text = password, onTextChange = { password = it }, placeholder = "Password")

        Button(onClick = { onSend(User(email, password)) }) {
            Text("Ingresar")
        }
    }
}