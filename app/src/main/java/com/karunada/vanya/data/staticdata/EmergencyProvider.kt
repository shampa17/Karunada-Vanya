package com.karunada.vanya.data.staticdata

import com.karunada.vanya.domain.model.EmergencyContact

/** Static emergency directory — extend or sync from CMS as needed. */
object EmergencyProvider {

    val contacts: List<EmergencyContact> = listOf(
        EmergencyContact(
            id = "fd_karnataka",
            title = "Karnataka Forest Department (HQ)",
            phone = "08022273171",
            districts = listOf("all"),
        ),
        EmergencyContact(
            id = "wildlife_rescue",
            title = "Wildlife rescue hotline (example)",
            phone = "09886013602",
            districts = listOf("all"),
        ),
        EmergencyContact(
            id = "police",
            title = "Police emergency",
            phone = "112",
            districts = listOf("all"),
        ),
        EmergencyContact(
            id = "bannerghatta_rescue",
            title = "Bannerghatta rescue desk",
            phone = "08029778357",
            districts = listOf("bangalore", "ramanagara"),
        ),
    )
}
