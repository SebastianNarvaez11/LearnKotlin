package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel

@Entity(
    tableName = "users",
    indices = [
        Index(value = ["email"], unique = true),
        Index(value = ["username"], unique = true)
    ]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Long,
    val username: String,
    val email: String,
    val password: String,
    val image: String? = null,
    val phone: String? = null,
    val accessToken: String? = null,
    val refreshToken: String? = null
) {
    fun toDomain(): UserModel {
        return UserModel(
            id = id,
            username = username,
            email = email,
            image = image,
            phone = phone,
            password = password
        )
    }
}
