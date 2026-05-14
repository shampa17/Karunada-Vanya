package com.karunada.vanya.presentation.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import com.karunada.vanya.domain.model.AlertAnimalType
import com.karunada.vanya.domain.model.AlertSeverity
import com.karunada.vanya.domain.repository.AlertRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

data class PostAlertUiState(
    val animal: AlertAnimalType = AlertAnimalType.ELEPHANT,
    val village: String = "",
    val description: String = "",
    val reporter: String = "",
    val severity: AlertSeverity = AlertSeverity.MEDIUM,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val imageUri: Uri? = null,
    val isSending: Boolean = false,
    val message: String? = null,
)

@HiltViewModel
class PostAlertViewModel @Inject constructor(
    private val alertRepository: AlertRepository,
    @ApplicationContext context: Context,
) : ViewModel() {

    private val fused by lazy { LocationServices.getFusedLocationProviderClient(context) }

    private val _state = MutableStateFlow(PostAlertUiState())
    val state: StateFlow<PostAlertUiState> = _state.asStateFlow()

    fun updateAnimal(value: AlertAnimalType) {
        _state.value = _state.value.copy(animal = value)
    }

    fun updateVillage(value: String) {
        _state.value = _state.value.copy(village = value)
    }

    fun updateDescription(value: String) {
        _state.value = _state.value.copy(description = value)
    }

    fun updateReporter(value: String) {
        _state.value = _state.value.copy(reporter = value)
    }

    fun updateSeverity(value: AlertSeverity) {
        _state.value = _state.value.copy(severity = value)
    }

    fun updateImage(uri: Uri?) {
        _state.value = _state.value.copy(imageUri = uri)
    }

    fun refreshLocation() {
        viewModelScope.launch {
            runCatching {
                val loc = fused.lastLocation.await()
                if (loc != null) {
                    _state.value = _state.value.copy(latitude = loc.latitude, longitude = loc.longitude)
                }
            }
        }
    }

    fun submit(onDone: (Boolean) -> Unit) {
        viewModelScope.launch {
            val s = _state.value
            val lat = s.latitude
            val lng = s.longitude
            if (lat == null || lng == null) {
                _state.value = s.copy(message = "GPS fix required")
                onDone(false)
                return@launch
            }
            _state.value = s.copy(isSending = true, message = null)
            val result = alertRepository.postAlert(
                animalType = s.animal,
                village = s.village,
                latitude = lat,
                longitude = lng,
                severity = s.severity,
                description = s.description,
                reporterName = s.reporter,
                imageUri = s.imageUri,
            )
            _state.value = _state.value.copy(isSending = false, message = result.exceptionOrNull()?.message)
            onDone(result.isSuccess)
        }
    }
}
