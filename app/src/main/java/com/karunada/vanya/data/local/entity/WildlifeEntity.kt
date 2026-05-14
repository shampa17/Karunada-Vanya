package com.karunada.vanya.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.karunada.vanya.domain.model.WildlifeCategory

@Entity(tableName = "wildlife_species")
data class WildlifeEntity(
    @PrimaryKey val id: String,
    val category: WildlifeCategory,
    val kannadaName: String,
    val englishName: String,
    val scientificName: String,
    val habitat: String,
    val ecologicalImportance: String,
    val funFactsJson: String,
    val conservationStatus: String,
    val imageUrl: String,
)
