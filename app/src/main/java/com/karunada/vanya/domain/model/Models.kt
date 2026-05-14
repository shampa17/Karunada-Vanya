package com.karunada.vanya.domain.model

import java.util.UUID

/** Severity maps to UI danger colors: High = Red, Medium = Orange, Low = Yellow */
enum class AlertSeverity {
    HIGH,
    MEDIUM,
    LOW
}

enum class AlertAnimalType(val apiKey: String) {
    ELEPHANT("elephant_movement"),
    LEOPARD("leopard_sighting"),
    TIGER("tiger_movement"),
    SNAKE("snake_spotted"),
    BEAR("bear_sighting");

    companion object {
        fun fromApi(key: String): AlertAnimalType =
            entries.find { it.apiKey == key } ?: ELEPHANT
    }
}

/**
 * Firestore-backed movement alert. Expires client-side after [TTL_MS] from timestamp.
 */
data class MovementAlert(
    val id: String = UUID.randomUUID().toString(),
    val animalType: AlertAnimalType,
    val village: String,
    val latitude: Double,
    val longitude: Double,
    val timestampMillis: Long,
    val severity: AlertSeverity,
    val imageUrl: String?,
    val description: String,
    val reporterName: String,
) {
    companion object {
        const val TTL_MS: Long = 6L * 60 * 60 * 1000 // 6 hours

        fun isExpired(timestampMillis: Long, nowMillis: Long = System.currentTimeMillis()): Boolean =
            nowMillis - timestampMillis > TTL_MS
    }
}

data class WildlifeSpecies(
    val id: String,
    val category: WildlifeCategory,
    val kannadaName: String,
    val englishName: String,
    val scientificName: String,
    val habitat: String,
    val ecologicalImportance: String,
    val funFacts: List<String>,
    val conservationStatus: String,
    /** Remote URL — Coil caches locally for offline reuse after first load */
    val imageUrl: String,
)

enum class WildlifeCategory {
    MAMMAL,
    REPTILE,
    BIRD,
    FLORA,
}

data class CoexistenceGuide(
    val id: String,
    /** Android string resource id for title */
    val titleRes: Int,
    /** Android string resource id for multi-line body */
    val bodyRes: Int,
)

data class ForestReserveInfo(
    val id: String,
    val name: String,
    val imageUrl: String,
    val biodiversity: String,
    val bestTime: String,
    val protectedSpecies: String,
)

data class EmergencyContact(
    val id: String,
    val title: String,
    val phone: String,
    /** Lowercase district tokens; include "all" for statewide */
    val districts: List<String>,
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
)

data class AiMessage(
    val role: AiRole,
    val content: String,
)

enum class AiRole {
    USER,
    MODEL,
}
