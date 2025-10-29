package com.raf.ispit.rmaKol.leaderboard.state

import com.raf.ispit.rmaKol.database.entities.LeaderboardDetails

data class LeaderBoardState(
    val scores: List<LeaderboardDetails> = listOf(),
    val numOfPlays: Map<String,Int> = mapOf()
)
