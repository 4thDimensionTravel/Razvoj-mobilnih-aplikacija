package com.raf.ispit.rmaKol.database.repository

import com.raf.ispit.rmaKol.database.AppDatabase
import com.raf.ispit.rmaKol.database.entities.LeaderboardDetails
import com.raf.ispit.rmaKol.database.entities.LeaderboardOnlyMyDetails
import com.raf.ispit.rmaKol.login.userstore.ProfileDataStore
import com.raf.ispit.rmaKol.networking.model.LeaderBoardApi
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.Dispatcher
import javax.inject.Inject

class LeaderboardRepository @Inject constructor(
    private val leaderBoardApi: LeaderBoardApi,
    private val database: AppDatabase,
    private val userData: ProfileDataStore
) {

    suspend fun fetchAllResults() : List<LeaderboardDetails> {
        val scores = withContext(Dispatchers.IO) {
            leaderBoardApi.getAllScores(2)
        }

        scores.forEach {
            if(it.nickname == userData.profileData.value.username){
                database.onlyMyLeaderboardDao().insertMyScore(LeaderboardOnlyMyDetails(category = 2, nickname = it.nickname,
                    result = it.result, createdAt = it.createdAt))
            }
        }

        return scores
    }


}