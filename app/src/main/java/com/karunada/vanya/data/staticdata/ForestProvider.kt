package com.karunada.vanya.data.staticdata

import com.karunada.vanya.domain.model.ForestReserveInfo

object ForestProvider {

    val reserves: List<ForestReserveInfo> = listOf(
        ForestReserveInfo(
            id = "bandipur",
            name = "Bandipur Tiger Reserve",
            imageUrl = "https://images.unsplash.com/photo-1500530855697-b586d89ba3ee?w=1200&q=80",
            biodiversity = "Dry deciduous forests, scrub-savanna mosaics; flagship tiger & elephant populations.",
            bestTime = "November–March for pleasant walks; summer mornings for waterhole activity.",
            protectedSpecies = "Tiger, elephant, gaur, dhole, hornbill suite.",
        ),
        ForestReserveInfo(
            id = "nagarhole",
            name = "Nagarhole (Rajiv Gandhi) National Park",
            imageUrl = "https://images.unsplash.com/photo-1470071459604-3b5ec3a7fe05?w=1200&q=80",
            biodiversity = "Moist & dry deciduous forests along Kabini backwaters.",
            bestTime = "Post-monsoon green glory or winter clarity.",
            protectedSpecies = "Tiger, leopard, Asiatic elephant, sloth bear.",
        ),
        ForestReserveInfo(
            id = "bannerghatta",
            name = "Bannerghatta National Park",
            imageUrl = "https://images.unsplash.com/photo-1441974231531-c6227db76b6e?w=1200&q=80",
            biodiversity = "Rocky scrub–forest edges touching Bengaluru peri-urban mosaic.",
            bestTime = "Early winter mornings; avoid peak holiday crowds.",
            protectedSpecies = "Elephant, leopard, slender loris habitats on edges.",
        ),
        ForestReserveInfo(
            id = "bhadr",
            name = "Bhadra Wildlife Sanctuary",
            imageUrl = "https://images.unsplash.com/photo-1516214104703-d870797883f5?w=1200&q=80",
            biodiversity = "Evergreen–deciduous gradients around Bhadra reservoir.",
            bestTime = "November–February boat & safari circuits.",
            protectedSpecies = "Tiger, leopard, lion-tailed macaque pockets.",
        ),
        ForestReserveInfo(
            id = "kali",
            name = "Kali Tiger Reserve",
            imageUrl = "https://images.unsplash.com/photo-1475924156734-496f6cac6ec1?w=1200&q=80",
            biodiversity = "Moist forests of Uttara Kannada; river Kali lifelines.",
            bestTime = "Winter for trekking clarity; monsoon for amphibian chorus.",
            protectedSpecies = "Tiger, black panther melanistic morphs, hornbills.",
        ),
    )
}
