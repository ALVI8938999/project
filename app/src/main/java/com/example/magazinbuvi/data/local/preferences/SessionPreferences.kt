package com.example.magazinbuvi.data.local.preferences

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.sessionDataStore by preferencesDataStore(name = "session_prefs")

class SessionPreferences(private val context: Context) {
    private val activeUserKey = intPreferencesKey("active_user_id")

    val activeUserId: Flow<Int?> = context.sessionDataStore.data.map { preferences ->
        preferences[activeUserKey]
    }

    suspend fun setActiveUserId(userId: Int?) {
        context.sessionDataStore.edit { preferences ->
            if (userId == null) {
                preferences.remove(activeUserKey)
            } else {
                preferences[activeUserKey] = userId
            }
        }
    }
}
