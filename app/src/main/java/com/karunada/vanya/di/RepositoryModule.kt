package com.karunada.vanya.di

import com.karunada.vanya.data.repository.AiRepositoryImpl
import com.karunada.vanya.data.repository.AlertRepositoryImpl
import com.karunada.vanya.data.repository.AuthRepositoryImpl
import com.karunada.vanya.data.repository.SettingsRepositoryImpl
import com.karunada.vanya.data.repository.WildlifeRepositoryImpl
import com.karunada.vanya.domain.repository.AiRepository
import com.karunada.vanya.domain.repository.AlertRepository
import com.karunada.vanya.domain.repository.AuthRepository
import com.karunada.vanya.domain.repository.SettingsRepository
import com.karunada.vanya.domain.repository.WildlifeRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindWildlife(repo: WildlifeRepositoryImpl): WildlifeRepository

    @Binds
    @Singleton
    abstract fun bindAlerts(repo: AlertRepositoryImpl): AlertRepository

    @Binds
    @Singleton
    abstract fun bindAuth(repo: AuthRepositoryImpl): AuthRepository

    @Binds
    @Singleton
    abstract fun bindAi(repo: AiRepositoryImpl): AiRepository

    @Binds
    @Singleton
    abstract fun bindSettings(repo: SettingsRepositoryImpl): SettingsRepository
}
