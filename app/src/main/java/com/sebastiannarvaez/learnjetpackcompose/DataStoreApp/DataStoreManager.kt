package com.sebastiannarvaez.learnjetpackcompose.DataStoreApp

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first


val Context.dataStore: DataStore<Preferences> by preferencesDataStore("DataStoreApp")

class DataStoreManager(val context: Context) {

    suspend fun createOrUpdateValue(key: String, value: String) {
        val formatedKey = stringPreferencesKey(key)

        context.dataStore.edit { preferences ->
            preferences[formatedKey] = value
        }
    }

    suspend fun getValue(key: String): String {
        val formatedKey = stringPreferencesKey(key)
        return context.dataStore.data.first()[formatedKey] ?: ""
    }
}