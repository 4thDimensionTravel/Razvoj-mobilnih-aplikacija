    package com.raf.ispit.rmaKol.catalogue.state

    import com.raf.ispit.rmaKol.database.entities.CatDetails

    data class CatsState(
        val listOfCats: List<CatDetails> = listOf(),
        val filteredCats: List<CatDetails> = listOf()
    )
