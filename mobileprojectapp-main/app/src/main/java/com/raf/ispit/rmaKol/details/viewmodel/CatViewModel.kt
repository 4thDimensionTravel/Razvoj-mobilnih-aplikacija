package com.raf.ispit.rmaKol.details.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.details.state.CatDetailsState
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


//Assisted inject se koristi zato sto catname nije standardni inject tj. ne moze da zna njegovu vrednost u runtime
@HiltViewModel(assistedFactory = CatViewModel.Factory::class)
class CatViewModel @AssistedInject constructor(
    @Assisted private val catname: String,
    private val database: AppDatabase
) : ViewModel() {

    @AssistedFactory interface Factory{
        fun create(catname: String) : CatViewModel
    }

    private val _state = MutableStateFlow(CatDetailsState())

    val state = _state.asStateFlow()

    private fun setState(reducer: CatDetailsState.() -> CatDetailsState)  = _state.getAndUpdate(reducer)

    init {
        setDetails()
    }

    private fun setDetails() {
        viewModelScope.launch {
            try {
                val cat = withContext(Dispatchers.IO) {
                    database.catDao().getSpecificCat(catname)
                }
                setState { copy(catDetails = cat) }
            } catch (error: Exception) {
                error.printStackTrace()
            }
        }
    }


}