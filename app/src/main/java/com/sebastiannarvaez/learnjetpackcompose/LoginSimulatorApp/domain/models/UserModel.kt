package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local.entity.UserEntity

data class UserModel(
    val id: Long,
    val username: String,
    val email: String,
    val password: String,
    val image: String? = null,
    val phone: String? = null,
) {
    fun toEntity(): UserEntity {
        return UserEntity(
            id = id,
            username = username,
            email = email,
            password = password,
            image = image,
            phone = phone,
        )
    }
}