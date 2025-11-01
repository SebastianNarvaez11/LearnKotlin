package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.di

import android.content.Context
import androidx.room.Room
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local.AppDatabase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "LoginSimulatorDatabase"
        ).build()
    }

    @Provides
    @Singleton
    fun provideUserDao(db: AppDatabase): UserDao {
        return db.userDao()
    }
}