package com.example.module5task4

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.example.module5task4.data.preferences.TodoPreferencesRepository


private const val PREFERENCES_NAME = "todo_preferences"

private val Context.dataStore: DataStore<Preferences>
        by preferencesDataStore(name = PREFERENCES_NAME)

class TodoApp : Application() {
    lateinit var preferencesRepository: TodoPreferencesRepository

    override fun onCreate() {
        super.onCreate()
        preferencesRepository = TodoPreferencesRepository(dataStore)
    }
}