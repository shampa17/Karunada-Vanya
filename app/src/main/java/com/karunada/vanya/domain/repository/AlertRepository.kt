package com.karunada.vanya.domain.repository

import android.net.Uri
import com.karunada.vanya.domain.model.AlertAnimalType
import com.karunada.vanya.domain.model.AlertSeverity
import com.karunada.vanya.domain.model.MovementAlert
import kotlinx.coroutines.flow.Flow

interface AlertRepository {
    val alerts: Flow<List<MovementAlert>>
    suspend fun postAlert(
        animalType: AlertAnimalType,
        village: String,
        latitude: Double,
        longitude: Double,
        severity: AlertSeverity,
        description: String,
        reporterName: String,
        imageUri: Uri?,
    ): Result<Unit>

    /** Removes expired rows from local cache (Firestore TTL enforced client-side). */
    suspend fun pruneExpiredCache()
}
