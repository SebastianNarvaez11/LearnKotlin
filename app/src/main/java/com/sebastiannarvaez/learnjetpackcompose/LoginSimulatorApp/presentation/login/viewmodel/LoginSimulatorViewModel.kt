package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase.DeleteUserUseCase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase.GetUserUseCase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase.SaveUserUseCase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase.UpdateUserUseCase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.login
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.loginWithFlow
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.validateEmail
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.validatePassword
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginSimulatorViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase,
    private val saveUserUseCase: SaveUserUseCase,
    private val updateUserUseCase: UpdateUserUseCase,
    private val deleteUserUseCase: DeleteUserUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<LoginUiState>(LoginUiState.Idle)
    val uiState = _uiState.asStateFlow()

    private var _uiEvent = MutableSharedFlow<UiEventState>()
    val uiEvent = _uiEvent.asSharedFlow()

    private var _formState by mutableStateOf(LoginFormState())
    val formState: LoginFormState get() = _formState

    private var _toggleLoginRegister by mutableStateOf(true)
    val toggleLoginRegister: Boolean get() = _toggleLoginRegister

    fun onToggleLoginRegister() {
        _toggleLoginRegister = !_toggleLoginRegister
    }

    fun onEmailChange(value: String) {
        _formState = _formState.copy(
            email = formState.email.copy(
                value = value,
                error = validateEmail(value)
            ),
        )
    }

    fun onEmailFocusChanged() {
        _formState = _formState.copy(
            email = _formState.email.copy(
                hasBeenTouched = true,
                error = validateEmail(_formState.email.value)
            ),
        )
    }

    fun onPasswordChange(value: String) {
        _formState = _formState.copy(
            password = _formState.password.copy(
                value = value,
                error = validatePassword(value)
            ),
        )
    }

    fun onPasswordFocusChanged() {
        _formState = _formState.copy(
            password = _formState.password.copy(
                hasBeenTouched = true,
                error = validatePassword(_formState.password.value)
            ),
        )
    }

    private fun validateForm() {
        onEmailFocusChanged()
        onPasswordFocusChanged()
    }

    fun onLogin() {
        validateForm()

        if (!_formState.isValidForm) return

        viewModelScope.launch {
            try {
                _uiState.update { LoginUiState.Loading }
                val result = login(_formState.email.value, _formState.password.value)
                _uiState.update { LoginUiState.Success(result) }
            } catch (e: Exception) {
                _uiState.update { LoginUiState.Error(e.message ?: "Ocurrio un error") }
            }
        }
    }

    fun performLoginFlow() {
//        comente las validaciones para forzar los errores en el flow de loginWithFlow
//        validateForm()
//
//        if (!_formState.isValidForm) return

        viewModelScope.launch {
            loginWithFlow(_formState.email.value, _formState.password.value)
                .catch { error ->
                    _uiState.update { LoginUiState.Error(error.message ?: "Ocurrio un error") }
                }
                .collect {
                    println("loginWithFlow")
                    _uiState.value = it
                }
        }
    }

    //    Room
    fun onSaveUser(user: UserModel) {
        viewModelScope.launch {
            _uiState.update { LoginUiState.Loading }

            saveUserUseCase(user)
                .onSuccess { userId ->
                    _uiState.update { LoginUiState.Idle }
                    _uiEvent.emit(UiEventState.ShowToast("Usuario guardado con id: $userId"))
                }
                .onFailure { e ->
                    _uiState.update { LoginUiState.Error(e.message ?: "Ocurrio un error") }
                }
        }
    }

    fun getUserOnce() {
        viewModelScope.launch {
            try {
                val user = getUserUseCase().firstOrNull()

                user?.let { user ->
                    _uiState.update { LoginUiState.Success(user) }
                }

            } catch (error: Exception) {
                _uiState.update {
                    LoginUiState.Error(
                        error.message ?: "Error al obtener el usuario"
                    )
                }
                println(error.message)
            }
        }
    }

    fun getUserAndObserveUserChanges() {
        viewModelScope.launch {
            getUserUseCase()
                .catch { error ->
                    _uiState.update {
                        LoginUiState.Error(
                            error.message ?: "Error al obtener el usuario"
                        )
                    }
                    println(error.message)
                }
                .collect { user ->
                    println("hubo un cambio en el usuario")
                    user?.let { user ->
                        _uiState.update { LoginUiState.Success(user) }
                    }
                }
        }
    }

    fun onUpdateUser() {
        val updatedUser = (_uiState.value as LoginUiState.Success).user.copy(
            username = "jhoan11",
            email = "jhoan@gmail.com"
        )

        viewModelScope.launch {
            updateUserUseCase(updatedUser)
                .onSuccess { println("Usuario actualizado") } //el usuario en el estado se actualiza automaticamente porque al detectar cambios en la base de datos ne el usuario se vuelve a emitir un valor actualizado por el flujo getUserAndObserveUserChanges
                .onFailure { e ->
                    _uiState.update {
                        LoginUiState.Error(
                            e.message ?: "Ocurrio un error"
                        )
                    }
                }
        }
    }

    fun onDeleteUser() {
        viewModelScope.launch {

            if (_uiState.value is LoginUiState.Success) {
                deleteUserUseCase((_uiState.value as LoginUiState.Success).user)
                    .onSuccess {
                        _uiState.update { LoginUiState.Idle }
                        _uiEvent.emit(UiEventState.ShowToast("Usuario borrado"))
                    }
                    .onFailure { e ->
                        _uiState.update { LoginUiState.Error(e.message ?: "Ocurrio un error") }
                    }
            }
        }
    }
}