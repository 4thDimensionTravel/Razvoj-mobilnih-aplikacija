package com.raf.ispit.rmaKol.gallery.state

import com.raf.ispit.rmaKol.database.entities.CatImage

data class CatGalleryState(
    val photos: List<CatImage> = listOf()
)
