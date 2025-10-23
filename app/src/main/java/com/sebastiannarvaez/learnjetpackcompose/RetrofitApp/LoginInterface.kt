package com.sebastiannarvaez.learnjetpackcompose.RetrofitApp

import com.sebastiannarvaez.learnjetpackcompose.RetrofitApp.entities.LoginRequest
import com.sebastiannarvaez.learnjetpackcompose.RetrofitApp.entities.LoginResponse
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface LoginInterface {

    @Headers("x-api-key: reqres-free-v1")
    @POST("/api/login")
    suspend fun login(@Body request: LoginRequest): LoginResponse
}