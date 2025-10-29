package com.raf.ispit.rmaKol.leaderboard.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.database.entities.LeaderboardDetails
import com.raf.ispit.rmaKol.database.repository.LeaderboardRepository
import com.raf.ispit.rmaKol.leaderboard.state.LeaderBoardState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class LeaderboardViewModel @Inject constructor(
    private val repository: LeaderboardRepository
):ViewModel(){

    private val _state = MutableStateFlow(LeaderBoardState())

    val state = _state.asStateFlow()

    private fun setState(reducer: LeaderBoardState.() -> LeaderBoardState) = _state.getAndUpdate(reducer)

    init {
        getScores()
    }

    private fun getScores() {
        viewModelScope.launch {
            try{
                val allScores = withContext(Dispatchers.Default){
                    repository.fetchAllResults()
                }
                setState { copy(scores = allScores) }
                countPlays(allScores)
            }catch (error: Exception){
                error.printStackTrace()
            }

        }
    }

    private fun countPlays(allScores: List<LeaderboardDetails>) {
        viewModelScope.launch {
            try{
                val nicknames : MutableMap<String,Int> = mutableMapOf()

                allScores.forEach {
                    if(!nicknames.containsKey(it.nickname)){
                        nicknames[it.nickname] = 1
                    }else{
                        nicknames[it.nickname] = nicknames[it.nickname]!! + 1
                    }
                }

                setState { copy(numOfPlays = nicknames) }
            }catch (error:Exception){
                error.printStackTrace()
            }

        }



    }


}