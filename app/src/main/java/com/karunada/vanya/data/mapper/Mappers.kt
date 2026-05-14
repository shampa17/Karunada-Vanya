package com.karunada.vanya.data.mapper

import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.GeoPoint
import com.karunada.vanya.data.local.entity.CachedAlertEntity
import com.karunada.vanya.data.local.entity.WildlifeEntity
import com.karunada.vanya.domain.model.AlertAnimalType
import com.karunada.vanya.domain.model.AlertSeverity
import com.karunada.vanya.domain.model.MovementAlert
import com.karunada.vanya.domain.model.WildlifeSpecies
import com.squareup.moshi.JsonAdapter
import com.squareup.moshi.Moshi
import com.squareup.moshi.Types

private val stringListType = Types.newParameterizedType(List::class.java, String::class.java)

fun WildlifeEntity.toDomain(moshi: Moshi): WildlifeSpecies {
    val adapter: JsonAdapter<List<String>> = moshi.adapter(stringListType)
    val facts = adapter.fromJson(funFactsJson).orEmpty()
    return WildlifeSpecies(
        id = id,
        category = category,
        kannadaName = kannadaName,
        englishName = englishName,
        scientificName = scientificName,
        habitat = habitat,
        ecologicalImportance = ecologicalImportance,
        funFacts = facts,
        conservationStatus = conservationStatus,
        imageUrl = imageUrl,
    )
}

fun WildlifeSpecies.toEntity(moshi: Moshi): WildlifeEntity {
    val adapter: JsonAdapter<List<String>> = moshi.adapter(stringListType)
    return WildlifeEntity(
        id = id,
        category = category,
        kannadaName = kannadaName,
        englishName = englishName,
        scientificName = scientificName,
        habitat = habitat,
        ecologicalImportance = ecologicalImportance,
        funFactsJson = adapter.toJson(funFacts),
        conservationStatus = conservationStatus,
        imageUrl = imageUrl,
    )
}

fun MovementAlert.toCachedEntity(): CachedAlertEntity =
    CachedAlertEntity(
        id = id,
        animalTypeKey = animalType.apiKey,
        village = village,
        latitude = latitude,
        longitude = longitude,
        timestampMillis = timestampMillis,
        severityKey = severity.name,
        imageUrl = imageUrl,
        description = description,
        reporterName = reporterName,
        cachedAtMillis = System.currentTimeMillis(),
    )

fun CachedAlertEntity.toDomain(): MovementAlert =
    MovementAlert(
        id = id,
        animalType = AlertAnimalType.fromApi(animalTypeKey),
        village = village,
        latitude = latitude,
        longitude = longitude,
        timestampMillis = timestampMillis,
        severity = runCatching { AlertSeverity.valueOf(severityKey) }.getOrDefault(AlertSeverity.MEDIUM),
        imageUrl = imageUrl,
        description = description,
        reporterName = reporterName,
    )

fun DocumentSnapshot.toMovementAlertOrNull(): MovementAlert? {
    val animalKey = getString("animalType") ?: return null
    val village = getString("village") ?: return null
    val ts = getLong("timestamp") ?: return null
    val severityStr = getString("severity") ?: "MEDIUM"
    val description = getString("description").orEmpty()
    val reporter = getString("reporterName").orEmpty().ifBlank { "Anonymous" }

    val gp = get("location") as? GeoPoint
    val lat: Double
    val lng: Double
    if (gp != null) {
        lat = gp.latitude
        lng = gp.longitude
    } else {
        val ln = get("latitude")
        val le = get("longitude")
        lat = (ln as? Number)?.toDouble() ?: return null
        lng = (le as? Number)?.toDouble() ?: return null
    }

    return MovementAlert(
        id = id,
        animalType = AlertAnimalType.fromApi(animalKey),
        village = village,
        latitude = lat,
        longitude = lng,
        timestampMillis = ts,
        severity = runCatching { AlertSeverity.valueOf(severityStr) }.getOrDefault(AlertSeverity.MEDIUM),
        imageUrl = getString("imageUrl"),
        description = description,
        reporterName = reporter,
    )
}
