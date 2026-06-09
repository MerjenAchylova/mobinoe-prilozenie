package com.example.myapplication

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Создаём DataStore для всего приложения
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "user_prefs")

data class UserState(
    val isLoggedIn: Boolean = false,
    val name: String = "",
    val email: String = ""
)

class UserPreferencesRepository(context: Context) {
    private val dataStore: DataStore<Preferences> = context.dataStore

    val userState: Flow<UserState> = dataStore.data.map { prefs ->
        UserState(
            isLoggedIn = prefs[IS_LOGGED_IN] ?: false,
            name = prefs[USER_NAME] ?: "",
            email = prefs[USER_EMAIL] ?: ""
        )
    }

    suspend fun login(name: String, email: String) {
        dataStore.edit { prefs ->
            prefs[IS_LOGGED_IN] = true
            prefs[USER_NAME] = name
            prefs[USER_EMAIL] = email
        }
    }

    suspend fun logout() {
        dataStore.edit { it.clear() }
    }

    companion object {
        val IS_LOGGED_IN = booleanPreferencesKey("is_logged_in")
        val USER_NAME = stringPreferencesKey("user_name")
        val USER_EMAIL = stringPreferencesKey("user_email")
    }
}