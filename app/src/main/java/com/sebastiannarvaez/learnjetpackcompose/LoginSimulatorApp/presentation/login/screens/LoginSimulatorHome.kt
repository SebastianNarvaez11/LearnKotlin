package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.screens

import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel.LoginSimulatorViewModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel.LoginUiState
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.components.CustomOutlineTextField
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel.UiEventState

//toca quietar el viewModel() que crea el view model automaticamente porque ahora estamos
// pasandole manuamente dependecias al view model, que son en este caso los casos de uso
//fun LoginSimulatorHome(viewModel: LoginSimulatorViewModel = viewModel())
//asi se hace manual:
//fun LoginSimulatorHome(viewModel: LoginSimulatorViewModel) {

@Composable
fun LoginSimulatorHome(viewModel: LoginSimulatorViewModel = hiltViewModel()) {
    val context = LocalContext.current
    val uiState by viewModel.uiState.collectAsState()

    var username by remember { mutableStateOf("sebas11") }

    LaunchedEffect(Unit) {
        viewModel.getUserOnce()
    }

    LaunchedEffect(Unit) {
        viewModel.uiEvent.collect { event ->
            when (event) {
                is UiEventState.ShowToast ->
                    Toast.makeText(
                        context,
                        event.message,
                        Toast.LENGTH_LONG
                    ).show()
            }
        }
    }

    Column(Modifier.fillMaxSize()) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            if (uiState !is LoginUiState.Success) {
                Switch(
                    checked = viewModel.toggleLoginRegister,
                    onCheckedChange = { viewModel.onToggleLoginRegister() })

                Text(if (!viewModel.toggleLoginRegister) "Iniciar Sesion" else "Registrarse")

                CustomOutlineTextField(
                    value = viewModel.formState.email.value,
                    onValueChange = { viewModel.onEmailChange(it) },
                    placeholder = "Email",
                    isError = viewModel.formState.email.shouldShowError,
                    errorMessage = viewModel.formState.email.error,
                    onFocusChanged = { viewModel.onEmailFocusChanged() })

                CustomOutlineTextField(
                    value = viewModel.formState.password.value,
                    onValueChange = { viewModel.onPasswordChange(it) },
                    placeholder = "Contraseña",
                    isError = viewModel.formState.password.shouldShowError,
                    errorMessage = viewModel.formState.password.error,
                    onFocusChanged = { viewModel.onPasswordFocusChanged() })

                AnimatedVisibility(visible = viewModel.toggleLoginRegister) {
                    CustomOutlineTextField(
                        value = username,
                        onValueChange = { username = it },
                        placeholder = "username",
                        isError = false,
                        errorMessage = "",
                        onFocusChanged = {}
                    )
                }


                if (!viewModel.toggleLoginRegister) {
                    Button(
                        onClick = { viewModel.onLogin() },
                        Modifier.fillMaxWidth(),
                        enabled = uiState != LoginUiState.Loading
                    ) {
                        Text("Iniciar Sesion")
                    }

                    Button(
                        onClick = { viewModel.performLoginFlow() },
                        Modifier.fillMaxWidth(),
                        enabled = uiState != LoginUiState.Loading
                    ) {
                        Text("Iniciar Sesion (usando Flows)")
                    }

                    Button(
                        onClick = { viewModel.getUserAndObserveUserChanges() },
                        Modifier.fillMaxWidth(),
                        enabled = uiState != LoginUiState.Loading
                    ) {
                        Text("Recuperar usuario guardado y escuchar cambios (Room)")
                    }
                } else {
                    Button(
                        onClick = {
                            val newUser = UserModel(
                                id = 0,
                                username = username,
                                email = viewModel.formState.email.value,
                                password = viewModel.formState.password.value
                            )

                            viewModel.onSaveUser(newUser)
                        },
                        Modifier.fillMaxWidth(),
                    ) {
                        Text("Guardar usuario (Room)")
                    }
                }
            }

        }

        when (val state = uiState) {
            LoginUiState.Loading -> {
                CircularProgressIndicator()
            }

            is LoginUiState.Pending -> Row {
                CircularProgressIndicator()
                Text(
                    text = state.message,
                    color = MaterialTheme.colorScheme.background,
                    modifier = Modifier.background(
                        Color.Green
                    )
                )
            }

            is LoginUiState.Error -> Text("Error: " + state.message, color = Color.Red)
            is LoginUiState.Success ->
                Column {
                    Text("Bienvenido: " + state.user.toString())

                    Button(onClick = { viewModel.onUpdateUser() }) {
                        Text("actualizar usuario")
                    }

                    Button(onClick = { viewModel.onDeleteUser() }) {
                        Text("borrar usuario")
                    }
                }

            LoginUiState.Idle -> null
        }
    }
}