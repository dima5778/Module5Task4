package com.example.module5task4.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.MutablePreferences
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

class TodoPreferencesRepository(
    private val dataStore: DataStore<Preferences>
) {
    companion object {
        val HIGHLIGHT_COMPLETED = booleanPreferencesKey("highlight_completed")
    }

    val highlightCompleted: Flow<Boolean> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences: Preferences ->
            preferences[HIGHLIGHT_COMPLETED] ?: false
        }

    suspend fun setHighlightCompleted(enabled: Boolean) {
        dataStore.edit { preferences: MutablePreferences ->
            preferences[HIGHLIGHT_COMPLETED] = enabled
        }
    }
}