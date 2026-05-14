package com.karunada.vanya.domain.repository

import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    val signedIn: Flow<Boolean>
    suspend fun signInAnonymously(): Result<Unit>
}
