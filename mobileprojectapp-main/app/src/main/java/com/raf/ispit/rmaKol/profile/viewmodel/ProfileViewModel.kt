package com.raf.ispit.rmaKol.profile.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.database.AppDatabase
import com.raf.ispit.rmaKol.database.entities.LeaderboardOnlyMyDetails
import com.raf.ispit.rmaKol.database.repository.LeaderboardRepository
import com.raf.ispit.rmaKol.login.userstore.ProfileDataStore
import com.raf.ispit.rmaKol.profile.state.ProfileState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val userData: ProfileDataStore,
    private val database: AppDatabase,
    private val repository: LeaderboardRepository
)
    : ViewModel() {

    private val _state = MutableStateFlow(ProfileState())
    val state = _state.asStateFlow()

    private fun setState(reducer: ProfileState.() -> ProfileState) = _state.getAndUpdate(reducer)

    init{
        setState { copy(userDetails = userData.profileData.value) }

        getScores()

    }

    private fun getScores() {
        viewModelScope.launch {
            val personalScores = withContext(Dispatchers.Default){
                database.onlyMyLeaderboardDao().getAllMyScores()
            }

            val allScores = withContext(Dispatchers.Default){
                repository.fetchAllResults()
            }


            val transformedScores = allScores.map {
                LeaderboardOnlyMyDetails(category = it.category, nickname = it.nickname, createdAt = it.createdAt, result = it.result)
            }

            for((index,score) in transformedScores.withIndex()){
                if(score.nickname == userData.profileData.value.username){
                    setState { copy(bestRanking = index + 1) }
                    setState { copy(highestScore = score) }
                    break
                }
            }

            setState { copy(allResults = personalScores) }
        }
    }

}