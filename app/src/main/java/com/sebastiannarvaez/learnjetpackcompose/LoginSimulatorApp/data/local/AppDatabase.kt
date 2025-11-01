package com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local.dao.UserDao
import com.sebastiannarvaez.learnjetpackcompose.LoginSimulatorApp.data.local.entity.UserEntity

@Database(entities = [UserEntity::class], version = Constants.DB_VERSION)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao

    //esta parte no le pongas tanta atencion, con la inyeccion de dependencias con hilt ya no sera necesaria
//    companion object {
//        @Volatile
//        private var INSTANCE: AppDatabase? = null
//
//        fun getInstance(context: Context): AppDatabase {
//            return INSTANCE ?: synchronized(this) {
//                Room.databaseBuilder(
//                    context.applicationContext,
//                    AppDatabase::class.java,
//                    "app_database"
//                ).build().also { INSTANCE = it }
//            }
//        }
//    }
}