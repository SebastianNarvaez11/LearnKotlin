package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel.LoginUiState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow

suspend fun login(email: String, password: String): UserModel {
    delay(3000)

    return UserModel(
        username = "Sebastian",
        id = 12312333,
        email = "sebas@gmail.com",
        image = "www.test.com/image",
        phone = "123123123",
        password = "1234567"
    )
}

fun loginWithFlow(email: String, password: String): Flow<LoginUiState> = flow {
    emit(LoginUiState.Loading)

    delay(3000)

    if (email.isEmpty() || password.isEmpty()) {
        //esto no caera en catch porque no es una exepcion, nosotros mismo estamo enviando el estado de error
        //pero con el  return@flow detiene el flow
        emit(LoginUiState.Error("La credenciales no pueden estar vacias"))
        return@flow
    }

    if (email != "sebas@gmail.com" || password != "1234567") {
        //esto caera en el catch, es como un error no controlado
        throw Exception("Credenciales incorrectas :(")
    }

    emit(LoginUiState.Pending("Validando email..."))

    delay(2000)

    emit(LoginUiState.Pending("Validando contraseña, ya casi :) ..."))

    delay(2000)

    emit(
        LoginUiState.Success(
            UserModel(
                username = "Sebastian",
                id = 12312333,
                email = "sebas@gmail.com",
                image = "www.test.com/image",
                phone = "123123123",
                password = "1234567"
            )
        )
    )
}