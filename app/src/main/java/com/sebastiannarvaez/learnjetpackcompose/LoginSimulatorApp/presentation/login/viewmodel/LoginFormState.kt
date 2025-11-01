package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel

data class LoginFormState(
    val email: FieldState = FieldState(value = "sebas@gmail.com"),
    val password: FieldState = FieldState(value = "1234567")
) {
    val isValidForm: Boolean get() = email.error == null && password.error == null
}