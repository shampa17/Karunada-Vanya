package com.karunada.vanya.utils

object InputValidator {

    fun sanitizeVillage(raw: String): String =
        raw.trim().take(120)

    fun sanitizeReporter(raw: String): String =
        raw.trim().take(80).ifBlank { "Anonymous" }

    fun sanitizeDescription(raw: String): String =
        raw.trim().take(500)

    fun isValidCoordinate(lat: Double, lng: Double): Boolean =
        lat in -90.0..90.0 && lng in -180.0..180.0 && !(lat == 0.0 && lng == 0.0)
}
