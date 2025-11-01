package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.repository

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local.dao.UserDao
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.models.UserModel
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

//TODO: HACER QUE ESTE UserRepositoryImp RECIBA EL DATA SOURCE, LOCAL: UserDao y Remoto:Retrofit
class UserRepositoryImp @Inject constructor(private val userDao: UserDao) : UserRepository {
//    fun login(email: String, password: String): Flow<UserModel?> {
//        return userDao.get(email, password).map { user ->
//            user?.toDomain() ?: throw Exception("Credenciales incorrectas")
//        }
//    }

    override fun get(): Flow<UserModel?> {
        return userDao.get().map { user -> user?.toDomain() }
    }

    override suspend fun save(user: UserModel): Long {
        return userDao.save(user.toEntity())
    }

    override suspend fun update(user: UserModel): Int {
        return userDao.update(user.toEntity())
    }

    override suspend fun delete(user: UserModel): Int {
        return userDao.delete(user.toEntity())
    }
}