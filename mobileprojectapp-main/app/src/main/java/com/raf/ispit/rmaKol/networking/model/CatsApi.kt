package com.raf.ispit.rmaKol.networking.model


import com.raf.ispit.rmaKol.database.entities.CatDetails
import com.raf.ispit.rmaKol.database.entities.CatImage
import retrofit2.http.GET
import retrofit2.http.Query

interface CatsApi {

    @GET("breeds")
    suspend fun getAllCats() : List<CatDetails>

    @GET("images/search")
    suspend fun getPhotosForABreed(@Query("limit") limit: Int = 10,@Query("breed_ids") breedID: String, @Query("format") format : String = "json") : List<CatImage>
}

