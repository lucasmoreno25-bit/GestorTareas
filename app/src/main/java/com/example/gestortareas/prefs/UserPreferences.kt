package com.example.gestortareas.prefs

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class UserPreferences(context: Context) {

    private val dataStore = context.applicationContext.dataStore
    private val showOnlyPendingKey = booleanPreferencesKey("show_only_pending")

    /** Valor inicial: false (mostrar todas). */
    val showOnlyPending: Flow<Boolean> = dataStore.data
        .catch { e -> if (e is IOException) emit(emptyPreferences()) else throw e }
        .map { prefs -> prefs[showOnlyPendingKey] ?: false }

    suspend fun setShowOnlyPending(value: Boolean) {
        dataStore.edit { prefs -> prefs[showOnlyPendingKey] = value }
    }
}
