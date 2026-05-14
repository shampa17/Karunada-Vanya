package com.karunada.vanya.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.karunada.vanya.domain.repository.SettingsRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "karunada_settings")

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
) : SettingsRepository {

    private val langKey = stringPreferencesKey("language_tag")

    override val languageTag: Flow<String> =
        context.dataStore.data.map { prefs ->
            prefs[langKey] ?: "en"
        }

    override suspend fun setLanguageTag(tag: String) {
        context.dataStore.edit { it[langKey] = tag }
    }
}
