package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.di

import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.repository.UserRepositoryImp
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.domain.repository.UserRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindUserRepository(impl: UserRepositoryImp): UserRepository
}