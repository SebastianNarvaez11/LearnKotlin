package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel

sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Pending(val message: String) : LoginUiState()
    data class Success(val user: UserModel) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}