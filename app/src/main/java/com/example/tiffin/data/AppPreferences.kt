
package com.example.tiffin.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// Create a persistent DataStore for Tiffin app preferences
private val Context.dataStore by preferencesDataStore(
    name = "tiffin_preferences"
)

class AppPreferences(private val context: Context) {

    companion object {
        // Stores how many times the app has been launched
        private val LAUNCH_COUNT = intPreferencesKey("launch_count")

        // Stores whether the demo purchase is completed
        private val IS_PAID = booleanPreferencesKey("is_paid")

        // Stores the exact time when the demo purchase was completed
        private val PURCHASE_TIME = longPreferencesKey("purchase_time")
    }

    // Read the saved app launch count
    val launchCount: Flow<Int> =
        context.dataStore.data.map { preferences ->
            preferences[LAUNCH_COUNT] ?: 0
        }

    // Read the saved purchase status
    val isPaid: Flow<Boolean> =
        context.dataStore.data.map { preferences ->
            preferences[IS_PAID] ?: false
        }

    // Read the saved purchase timestamp
    val purchaseTime: Flow<Long> =
        context.dataStore.data.map { preferences ->
            preferences[PURCHASE_TIME] ?: 0L
        }

    // Increase app launch count by one
    suspend fun incrementLaunchCount() {
        context.dataStore.edit { preferences ->
            val current = preferences[LAUNCH_COUNT] ?: 0
            preferences[LAUNCH_COUNT] = current + 1
        }
    }

    // Save demo purchase status and purchase time together
    suspend fun savePurchase(purchaseTimeMillis: Long) {
        context.dataStore.edit { preferences ->
            preferences[IS_PAID] = true
            preferences[PURCHASE_TIME] = purchaseTimeMillis
        }
    }
}
