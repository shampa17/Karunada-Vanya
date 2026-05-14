package com.karunada.vanya.domain.repository

import com.karunada.vanya.domain.model.WildlifeCategory
import com.karunada.vanya.domain.model.WildlifeSpecies
import kotlinx.coroutines.flow.Flow

interface WildlifeRepository {
    fun observeSpecies(query: String, category: WildlifeCategory?): Flow<List<WildlifeSpecies>>
    suspend fun ensureSeeded()
}
