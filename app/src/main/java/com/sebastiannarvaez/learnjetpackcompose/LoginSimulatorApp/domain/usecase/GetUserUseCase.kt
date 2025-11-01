package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.usecase

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.repository.UserRepositoryImp
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetUserUseCase @Inject constructor(private val userRepository: UserRepository) {
    operator fun invoke(): Flow<UserModel?> {
        return userRepository.get()
    }
}