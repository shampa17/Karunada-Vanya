package com.karunada.vanya.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Cached Firestore alerts for offline viewing of recently synced items */
@Entity(tableName = "cached_alerts")
data class CachedAlertEntity(
    @PrimaryKey val id: String,
    val animalTypeKey: String,
    val village: String,
    val latitude: Double,
    val longitude: Double,
    val timestampMillis: Long,
    val severityKey: String,
    val imageUrl: String?,
    val description: String,
    val reporterName: String,
    val cachedAtMillis: Long,
)
