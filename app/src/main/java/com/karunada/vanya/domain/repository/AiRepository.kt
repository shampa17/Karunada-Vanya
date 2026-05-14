package com.karunada.vanya.domain.repository

interface AiRepository {
    suspend fun wildlifeChat(prompt: String): Result<String>
    suspend fun safetyAdvice(prompt: String): Result<String>
    suspend fun summarizeAlerts(recentAlertsText: String): Result<String>
}
