package com.raf.ispit.rmaKol.details.state

import com.raf.ispit.rmaKol.database.entities.CatDetails

data class CatDetailsState(
    val catDetails: CatDetails = CatDetails.emptyDetails
)
