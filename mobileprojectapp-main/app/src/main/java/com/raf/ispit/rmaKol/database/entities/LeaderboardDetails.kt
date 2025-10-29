package com.raf.ispit.rmaKol.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

@Serializable
data class LeaderboardDetails(
    val category: Int,
    val nickname: String,
    val result: Float,
    val createdAt: Long
){
    companion object {
        val EMPTY = LeaderboardDetails(2,
            "toki",
            100.00f,
            System.currentTimeMillis())
    }
}

@Entity(tableName = "myscores")
data class LeaderboardOnlyMyDetails(
    val category: Int,
    val nickname: String,
    val result: Float,
    @PrimaryKey
    val createdAt: Long,
){
    companion object {
        val EMPTY = LeaderboardOnlyMyDetails(category = 2, nickname = "", result = 0.0f, createdAt = System.currentTimeMillis())
    }
}

@Serializable
data class LeaderboardDetailsApi(
    val nickname: String,
    val result: Float,
    val category: Int,
)