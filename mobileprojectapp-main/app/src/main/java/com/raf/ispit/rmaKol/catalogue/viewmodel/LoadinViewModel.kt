package com.raf.ispit.rmaKol.home.mockscreen.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.database.repository.CatsRepository
import com.raf.ispit.rmaKol.database.repository.LeaderboardRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class LoadinViewModel @Inject constructor(
  private val repository: CatsRepository,
  private val repository2: LeaderboardRepository
) : ViewModel() {

    init{
        fetchScores()
        fetchCats()
    }

    private fun fetchScores() {
        viewModelScope.launch {
            try{
                val scores = withContext(Dispatchers.IO){
                    repository2.fetchAllResults()
                }
            }catch (error:Exception){
                error.printStackTrace()
            }
        }

    }

    private fun fetchCats() {
        viewModelScope.launch {
            try {
                val cats = withContext(Dispatchers.IO) {
                    repository.fetchAllCats()
                }
            }catch (error : Exception){
                error.printStackTrace()
            }
        }
    }

}