package com.karunada.vanya.data.dto

import com.karunada.vanya.domain.model.WildlifeCategory

data class WildlifeRootDto(val species: List<WildlifeSpeciesDto>)

data class WildlifeSpeciesDto(
    val id: String,
    val category: WildlifeCategory,
    val kannadaName: String,
    val englishName: String,
    val scientificName: String,
    val habitat: String,
    val ecologicalImportance: String,
    val funFacts: List<String>,
    val conservationStatus: String,
    val imageUrl: String,
)
