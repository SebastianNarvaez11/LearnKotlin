package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.repository.UserRepositoryImp
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.repository.UserRepository
import kotlinx.coroutines.delay
import javax.inject.Inject

class SaveUserUseCase @Inject constructor(private val userRepository: UserRepository) {
    suspend operator fun invoke(user: UserModel): Result<Long> {
        try {
            delay(2000)
            val userId = userRepository.save(user)
            return Result.success(userId)
        } catch (e: Exception) {
            return Result.failure(e)
        }
    }
}