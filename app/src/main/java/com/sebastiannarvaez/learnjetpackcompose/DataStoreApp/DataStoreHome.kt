package com.sebastiannarvaez.learnjetpackcompose.DataStoreApp

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import kotlinx.coroutines.launch

const val KEY_NAME = "NAME"

@Composable
fun DataStoreHome() {
    val context = LocalContext.current
    val dataStore = remember { DataStoreManager(context) }

    var text by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    LaunchedEffect(Unit) {
        name = dataStore.getValue(KEY_NAME)
    }

    Column(modifier = Modifier.fillMaxSize()) {
        Text(name)

        OutlinedTextField(text, onValueChange = { text = it }, modifier = Modifier.fillMaxWidth())

        Button(onClick = {
            scope.launch {
                dataStore.createOrUpdateValue(KEY_NAME, text)
                text = ""
                name = dataStore.getValue(KEY_NAME)
            }
        }) {
            Text("Guardar")
        }
    }
}