package com.karunada.vanya.data.staticdata

import com.karunada.vanya.R
import com.karunada.vanya.domain.model.CoexistenceGuide

object CoexistenceCatalog {

    fun guides(): List<CoexistenceGuide> = listOf(
        CoexistenceGuide(
            id = "elephant_farm",
            titleRes = R.string.guide_elephant_farm_title,
            bodyRes = R.string.guide_elephant_farm_body,
        ),
        CoexistenceGuide(
            id = "leopard_school",
            titleRes = R.string.guide_leopard_school_title,
            bodyRes = R.string.guide_leopard_school_body,
        ),
        CoexistenceGuide(
            id = "snake_house",
            titleRes = R.string.guide_snake_house_title,
            bodyRes = R.string.guide_snake_house_body,
        ),
        CoexistenceGuide(
            id = "tiger",
            titleRes = R.string.guide_tiger_sighting_title,
            bodyRes = R.string.guide_tiger_sighting_body,
        ),
        CoexistenceGuide(
            id = "boar",
            titleRes = R.string.guide_boar_title,
            bodyRes = R.string.guide_boar_body,
        ),
    )
}
