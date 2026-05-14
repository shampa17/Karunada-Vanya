package com.karunada.vanya.data.repository

import android.net.Uri
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.GeoPoint
import com.google.firebase.firestore.Query
import com.google.firebase.storage.FirebaseStorage
import com.karunada.vanya.data.local.AppDatabase
import com.karunada.vanya.data.mapper.toCachedEntity
import com.karunada.vanya.data.mapper.toDomain
import com.karunada.vanya.data.mapper.toMovementAlertOrNull
import com.karunada.vanya.domain.model.AlertAnimalType
import com.karunada.vanya.domain.model.AlertSeverity
import com.karunada.vanya.domain.model.MovementAlert
import com.karunada.vanya.domain.repository.AlertRepository
import com.karunada.vanya.utils.InputValidator
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AlertRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage,
    db: AppDatabase,
) : AlertRepository {

    private val dao = db.cachedAlertDao()
    private val ioScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override val alerts: Flow<List<MovementAlert>> = callbackFlow {
        val registration = firestore.collection("alerts")
            .orderBy("timestamp", Query.Direction.DESCENDING)
            .limit(150)
            .addSnapshotListener { snapshot, error ->
                val now = System.currentTimeMillis()
                if (snapshot != null) {
                    val items = snapshot.documents
                        .mapNotNull { doc -> doc.toMovementAlertOrNull() }
                        .filter { !MovementAlert.isExpired(it.timestampMillis, now) }
                    ioScope.launch {
                        runCatching {
                            dao.upsertAll(items.map { it.toCachedEntity() })
                            dao.deleteOlderThan(now - MovementAlert.TTL_MS * 3)
                        }
                    }
                    trySend(items)
                } else {
                    ioScope.launch {
                        val cached = dao.getAll()
                            .map { it.toDomain() }
                            .filter { !MovementAlert.isExpired(it.timestampMillis, now) }
                        trySend(cached)
                    }
                }
            }
        awaitClose { registration.remove() }
    }

    override suspend fun postAlert(
        animalType: AlertAnimalType,
        village: String,
        latitude: Double,
        longitude: Double,
        severity: AlertSeverity,
        description: String,
        reporterName: String,
        imageUri: Uri?,
    ): Result<Unit> = runCatching {
        val v = InputValidator.sanitizeVillage(village)
        val r = InputValidator.sanitizeReporter(reporterName)
        val d = InputValidator.sanitizeDescription(description)
        require(v.isNotBlank()) { "Village required" }
        require(InputValidator.isValidCoordinate(latitude, longitude)) { "GPS invalid" }

        val imageUrl: String? = imageUri?.let { uri ->
            val ref = storage.reference.child("alerts/${UUID.randomUUID()}.jpg")
            ref.putFile(uri).await()
            ref.downloadUrl.await().toString()
        }

        val payload = hashMapOf(
            "animalType" to animalType.apiKey,
            "village" to v,
            "latitude" to latitude,
            "longitude" to longitude,
            "location" to GeoPoint(latitude, longitude),
            "timestamp" to System.currentTimeMillis(),
            "severity" to severity.name,
            "description" to d,
            "reporterName" to r,
            "imageUrl" to imageUrl,
        )

        firestore.collection("alerts").add(payload).await()
    }

    override suspend fun pruneExpiredCache() {
        val cutoff = System.currentTimeMillis() - MovementAlert.TTL_MS * 4
        dao.deleteOlderThan(cutoff)
    }
}
