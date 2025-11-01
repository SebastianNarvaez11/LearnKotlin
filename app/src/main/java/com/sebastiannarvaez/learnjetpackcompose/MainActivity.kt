package com.sebastiannarvaez.learnjetpackcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.sebastiannarvaez.learnjetpackcompose.ExpensesApp.ExpensesHomeScreen
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local.AppDatabase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.repository.UserRepositoryImp
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.repository.UserRepository
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase.DeleteUserUseCase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase.GetUserUseCase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase.SaveUserUseCase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase.UpdateUserUseCase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.screens.LoginSimulatorHome
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.presentation.login.viewmodel.LoginSimulatorViewModel
import com.sebastiannarvaez.learnjetpackcompose.ui.theme.LearnJetpackComposeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // --- Crea todas las dependencias manualmente, (esto se ira cuando usemos hilt) ---
//        val db = AppDatabase.getInstance(this)
//        val userDao = db.userDao()
//        val repository: UserRepository = UserRepositoryImp(userDao)
//        val getUserUseCase = GetUserUseCase(repository)
//        val saveUserUseCase = SaveUserUseCase(repository)
//        val updateUserUseCase = UpdateUserUseCase(repository)
//        val deleteUserUseCase = DeleteUserUseCase(repository)
//
//        val loginViewModel =
//            LoginSimulatorViewModel(
//                getUserUseCase,
//                saveUserUseCase,
//                updateUserUseCase,
//                deleteUserUseCase
//            )

        setContent {
            LearnJetpackComposeTheme {
                LayoutContainer {
                    LoginSimulatorHome()
//                    LoginSimulatorHome(viewModel = loginViewModel)
//                    HomeScreen()
//                    ExpensesHomeScreen()
//                    DataStoreHome()
//                    RetrofitAppHome()
                }
            }
        }
    }
}

@Composable
fun LayoutContainer(
    content: @Composable () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Scaffold { innerPadding ->
        Box(
            Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .pointerInput(Unit) {
                    detectTapGestures { onTap ->
                        focusManager.clearFocus()
                    }
                }
                .padding(horizontal = 16.dp)
                .padding(top = 16.dp)) {
            content()
        }
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainPreview() {
    LearnJetpackComposeTheme {
        LayoutContainer {
            ExpensesHomeScreen()
        }
    }
}