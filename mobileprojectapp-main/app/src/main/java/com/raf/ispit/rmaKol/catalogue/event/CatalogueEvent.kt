package com.raf.ispit.rmaKol.catalogue.event


//Seald se koristi da bi se ogranicile klase koje mogu da naslede zatvorenu(sealed) klasu
//npr ovde kad bi bilo i clickEvent ako bi bili interfejsi onda bi mogli svuda da se implementiraju
//ovako to nije moguce
sealed class CatalogueEvent {
    data class SearchEvent(
        val queryParam: String,
    ) : CatalogueEvent()
}