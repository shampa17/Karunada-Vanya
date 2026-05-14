package com.karunada.vanya.data.repository

import com.karunada.vanya.BuildConfig
import com.karunada.vanya.data.remote.gemini.GeminiApi
import com.karunada.vanya.data.remote.gemini.GeminiContent
import com.karunada.vanya.data.remote.gemini.GeminiPart
import com.karunada.vanya.data.remote.gemini.GeminiRequest
import com.karunada.vanya.domain.repository.AiRepository
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Gemini-backed GenAI layer with simple prompts for wildlife Q&A, safety coaching, and summaries.
 * Configure GEMINI_API_KEY in local.properties for release-quality responses.
 */
@Singleton
class AiRepositoryImpl @Inject constructor(
    private val api: GeminiApi,
) : AiRepository {

    override suspend fun wildlifeChat(prompt: String): Result<String> =
        generate(
            system = "You are Karunada-Vanya, a concise Karnataka wildlife educator for villages.",
            user = prompt,
        )

    override suspend fun safetyAdvice(prompt: String): Result<String> =
        generate(
            system = "You are a calm safety coach for Karnataka forest-border villages. Give short DO/DON'T steps.",
            user = prompt,
        )

    override suspend fun summarizeAlerts(recentAlertsText: String): Result<String> =
        generate(
            system = "Summarize wildlife movement alerts for villagers in clear Kannada-English mix if helpful.",
            user = recentAlertsText,
        )

    private suspend fun generate(system: String, user: String): Result<String> {
        val key = BuildConfig.GEMINI_API_KEY
        if (key.isBlank()) {
            return Result.failure(IllegalStateException("Add GEMINI_API_KEY to local.properties"))
        }
        return runCatching {
            val combined = buildString {
                appendLine(system.trim())
                appendLine()
                append(user.trim())
            }
            val body = GeminiRequest(
                contents = listOf(
                    GeminiContent(parts = listOf(GeminiPart(text = combined))),
                ),
            )
            val response = api.generateContent(key, body)
            val text = response.candidates
                ?.firstOrNull()
                ?.content
                ?.parts
                ?.firstOrNull()
                ?.text
                ?: error("Empty AI response")
            text
        }
    }
}
