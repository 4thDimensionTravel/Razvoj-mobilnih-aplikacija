package com.raf.ispit.rmaKol.gallery.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.gallery.state.CatGalleryState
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

@HiltViewModel(assistedFactory = CatGalleryVM.Factory::class)
class CatGalleryVM @AssistedInject constructor(
    @Assisted private val catid: String,
    private val database: AppDatabase
) : ViewModel() {

    private val _state = MutableStateFlow(CatGalleryState())

    val state = _state.asStateFlow()

    @AssistedFactory
    interface Factory{
        fun create(catname: String) : CatGalleryVM
    }

    private fun setState(reducer: CatGalleryState.() -> CatGalleryState) = _state.getAndUpdate(reducer)

    init{
        fetchPhotos()
    }

    private fun fetchPhotos() {
        viewModelScope.launch {
            try{
                val catImages = withContext(Dispatchers.Default){
                    database.catDao().getImagesForACat(catid)
                }

                setState { copy(photos = catImages) }
            }catch (error: Exception){
                error.printStackTrace()
            }
        }
    }

}