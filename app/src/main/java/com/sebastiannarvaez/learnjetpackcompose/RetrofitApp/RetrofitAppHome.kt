package com.sebastiannarvaez.learnjetpackcompose.RetrofitApp

import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.sebastiannarvaez.learnjetpackcompose.RetrofitApp.entities.LoginRequest
import com.sebastiannarvaez.learnjetpackcompose.RetrofitApp.entities.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Composable
fun RetrofitAppHome() {
    val context = LocalContext.current

    val retrofit = remember {
        Retrofit.Builder()
            .baseUrl("https://reqres.in")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val api = remember { retrofit.create(LoginInterface::class.java) }

    val scope = rememberCoroutineScope()

    fun onLogin(user: User) {
        scope.launch { //Dispatchers.Main
            try {
                val response = api.login(LoginRequest(user.email, user.password)) //retrofit la lanza en Dispatcher.IO
                Toast.makeText(context, "Token: ${response.token}", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Toast.makeText(context, e.message ?: "Error desconocido", Toast.LENGTH_SHORT).show()
            }
        }
    }


    Column(
        Modifier
            .fillMaxSize()
    ) {
        Text("Iniciar sesion")

        LoginForm() { user ->
            onLogin(user)
        }
    }
}