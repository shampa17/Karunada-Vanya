package com.karunada.vanya.data.repository

import android.content.Context
import com.karunada.vanya.data.dto.WildlifeRootDto
import com.karunada.vanya.data.local.AppDatabase
import com.karunada.vanya.data.mapper.toDomain
import com.karunada.vanya.data.mapper.toEntity
import com.karunada.vanya.domain.model.WildlifeCategory
import com.karunada.vanya.domain.model.WildlifeSpecies
import com.karunada.vanya.domain.repository.WildlifeRepository
import com.squareup.moshi.Moshi
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class WildlifeRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
    db: AppDatabase,
    private val moshi: Moshi,
) : WildlifeRepository {

    private val dao = db.wildlifeDao()

    override suspend fun ensureSeeded() {
        if (dao.count() > 0) return
        val json = context.assets.open("wildlife.json").bufferedReader().use { it.readText() }
        val adapter = moshi.adapter(WildlifeRootDto::class.java)
        val root = adapter.fromJson(json) ?: return
        val entities = root.species.map { dto ->
            WildlifeSpecies(
                id = dto.id,
                category = dto.category,
                kannadaName = dto.kannadaName,
                englishName = dto.englishName,
                scientificName = dto.scientificName,
                habitat = dto.habitat,
                ecologicalImportance = dto.ecologicalImportance,
                funFacts = dto.funFacts,
                conservationStatus = dto.conservationStatus,
                imageUrl = dto.imageUrl,
            ).toEntity(moshi)
        }
        dao.upsertAll(entities)
    }

    override fun observeSpecies(query: String, category: WildlifeCategory?): Flow<List<WildlifeSpecies>> {
        return dao.observeAll().map { list ->
            list.map { it.toDomain(moshi) }
                .filter { sp ->
                    val q = query.trim().lowercase()
                    val catOk = category == null || sp.category == category
                    val textOk = q.isBlank() ||
                        sp.englishName.lowercase().contains(q) ||
                        sp.kannadaName.lowercase().contains(q) ||
                        sp.scientificName.lowercase().contains(q)
                    catOk && textOk
                }
        }
    }
}
