package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.repository.UserRepositoryImp
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.repository.UserRepository
import javax.inject.Inject

class DeleteUserUseCase @Inject constructor(private val userRepository: UserRepository) {
    suspend operator fun invoke(user: UserModel): Result<Int> {
        try {
            val result = userRepository.delete(user)
            return Result.success(result)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}