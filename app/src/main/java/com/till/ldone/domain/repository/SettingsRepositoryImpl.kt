package com.till.ldone.domain.repository

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException
import javax.inject.Inject

class SettingsRepositoryImpl @Inject constructor(
    private val store: DataStore<Preferences>
) : SettingsRepository {

    private companion object {
        val WELCOME_SEEN = booleanPreferencesKey("welcome_seen")
    }

    override val welcomeSeen: Flow<Boolean> = store.data
        .catch { error ->
            if (error is IOException) emit(emptyPreferences()) else throw error
        }
        .map { preferences -> preferences[WELCOME_SEEN] ?: false }

    override suspend fun setWelcomeSeen() {
        store.edit { preferences -> preferences[WELCOME_SEEN] = true }
    }


}