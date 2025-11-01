package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel

sealed class UiEventState {
    data class ShowToast(val message: String) : UiEventState()
}