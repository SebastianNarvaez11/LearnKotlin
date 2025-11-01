package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.repository

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun get(): Flow<UserModel?>

    suspend fun save(user: UserModel): Long

    suspend fun update(user: UserModel): Int

    suspend fun delete(user: UserModel): Int
}