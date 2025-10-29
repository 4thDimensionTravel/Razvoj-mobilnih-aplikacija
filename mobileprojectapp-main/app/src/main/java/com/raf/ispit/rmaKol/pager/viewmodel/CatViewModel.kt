package com.raf.ispit.rmaKol.pager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.pager.state.CatPagerState
import com.raf.ispit.rmaKol.database.AppDatabase
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@HiltViewModel(assistedFactory = CatViewModel.Factory::class)
class CatViewModel @AssistedInject constructor(
    @Assisted private val catid: String,
    @Assisted private val index: Int,
    private val database: AppDatabase
): ViewModel() {

    private val _state = MutableStateFlow(CatPagerState())

    val state = _state.asStateFlow()

    private fun setState(reducer: CatPagerState.() -> CatPagerState) =  _state.getAndUpdate(reducer)

    @AssistedFactory
    interface Factory{
        fun create(catid: String, cindex: Int) : CatViewModel
    }

    init {
        getPhotos()
    }

    private fun getPhotos() {
        viewModelScope.launch {
            setState { copy(initialIndex = index) }

            try{
                val catimages = withContext(Dispatchers.Default){
                    database.catDao().getImagesForACat(catid)
                }
                setState { copy(images = catimages) }

            }catch (error: Exception){
                error.printStackTrace()
            }
        }
    }


}