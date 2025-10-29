package com.raf.ispit.rmaKol.pager.state

import com.raf.ispit.rmaKol.database.entities.CatImage

data class CatPagerState(
    val images: List<CatImage> = listOf(),
    val initialIndex: Int = 0,
)