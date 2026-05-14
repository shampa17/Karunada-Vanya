package com.karunada.vanya.domain.repository

import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val languageTag: Flow<String>
    suspend fun setLanguageTag(tag: String)
}
