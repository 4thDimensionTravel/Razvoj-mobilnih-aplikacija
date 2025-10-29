package com.raf.ispit.rmaKol.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.raf.ispit.rmaKol.database.entities.LeaderboardOnlyMyDetails

@Dao
interface OnlyMyLeaderboardDao{
    @Upsert
    fun insertMyScore(score: LeaderboardOnlyMyDetails)

    @Query("SELECT * FROM myscores")
    fun getAllMyScores() : List<LeaderboardOnlyMyDetails>
}