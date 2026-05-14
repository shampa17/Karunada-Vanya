package com.karunada.vanya.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.karunada.vanya.domain.repository.AiRepository
import com.karunada.vanya.domain.repository.AlertRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AiViewModel @Inject constructor(
    private val aiRepository: AiRepository,
    private val alertRepository: AlertRepository,
) : ViewModel() {

    private val _wildlifePrompt = MutableStateFlow("")
    val wildlifePrompt: StateFlow<String> = _wildlifePrompt.asStateFlow()

    private val _safetyPrompt = MutableStateFlow("")
    val safetyPrompt: StateFlow<String> = _safetyPrompt.asStateFlow()

    private val _output = MutableStateFlow("")
    val output: StateFlow<String> = _output.asStateFlow()

    fun updateWildlifePrompt(value: String) {
        _wildlifePrompt.value = value
    }

    fun updateSafetyPrompt(value: String) {
        _safetyPrompt.value = value
    }

    fun askWildlife() {
        viewModelScope.launch {
            val result = aiRepository.wildlifeChat(_wildlifePrompt.value)
            _output.value = result.getOrElse { it.message ?: it.toString() }
        }
    }

    fun askSafety() {
        viewModelScope.launch {
            val result = aiRepository.safetyAdvice(_safetyPrompt.value)
            _output.value = result.getOrElse { it.message ?: it.toString() }
        }
    }

    fun summarizeAlerts() {
        viewModelScope.launch {
            val alerts = alertRepository.alerts.first()
            val lines = alerts.joinToString("\n") {
                "${it.animalType.name} @ ${it.village} sev:${it.severity.name} ${it.description}"
            }.ifBlank { "No active alerts." }
            val result = aiRepository.summarizeAlerts(lines)
            _output.value = result.getOrElse { it.message ?: it.toString() }
        }
    }
}
