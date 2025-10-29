package com.raf.ispit.rmaKol.profile.state

import com.raf.ispit.rmaKol.database.entities.LeaderboardOnlyMyDetails
import com.raf.ispit.rmaKol.login.userstore.UserData

data class ProfileState(
    val userDetails: UserData = UserData.EMPTY,
    val highestScore: LeaderboardOnlyMyDetails = LeaderboardOnlyMyDetails.EMPTY,
    val bestRanking: Int = 1,
    val allResults: List<LeaderboardOnlyMyDetails> = listOf()
)
