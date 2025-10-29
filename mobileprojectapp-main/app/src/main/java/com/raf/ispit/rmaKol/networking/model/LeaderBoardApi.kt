package com.raf.ispit.rmaKol.networking.model

import com.raf.ispit.rmaKol.database.entities.LeaderboardDetails
import com.raf.ispit.rmaKol.database.entities.LeaderboardDetailsApi
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface LeaderBoardApi {

    @GET("leaderboard")
    suspend fun getAllScores(@Query("category") category: Int): List<LeaderboardDetails>

    @POST("leaderboard")
    suspend fun postMyScore(@Body result: LeaderboardDetailsApi)

}