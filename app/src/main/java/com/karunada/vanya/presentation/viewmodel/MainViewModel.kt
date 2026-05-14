package com.karunada.vanya.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karunada.vanya.domain.repository.AuthRepository
import com.karunada.vanya.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    authRepository: AuthRepository,
    settingsRepository: SettingsRepository,
) : ViewModel() {

    val languageTag: StateFlow<String> =
        settingsRepository.languageTag.stateIn(viewModelScope, SharingStarted.Eagerly, "en")

    init {
        viewModelScope.launch {
            authRepository.signInAnonymously()
        }
    }
}
