package com.raf.ispit.rmaKol.catalogue.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.catalogue.event.CatalogueEvent
import com.raf.ispit.rmaKol.catalogue.state.CatsState
import com.raf.ispit.rmaKol.database.AppDatabase
import com.raf.ispit.rmaKol.database.repository.CatsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject




@HiltViewModel
class CatsViewModel @Inject constructor(
    private val repository: CatsRepository,
    private val database: AppDatabase
) : ViewModel(){


    private val _state = MutableStateFlow(CatsState())
    val state = _state.asStateFlow()
    private fun setState(reducer: CatsState.() -> CatsState) = _state.getAndUpdate(reducer)

    private val events = MutableSharedFlow<CatalogueEvent>()
    fun setEvent(event: CatalogueEvent) = viewModelScope.launch{events.emit(event)}

    init{
        fetchCats()
        observeEvents()
    }

    private fun observeEvents() {
        viewModelScope.launch {
            events.collect{ event ->
                if (event is CatalogueEvent.SearchEvent) {
                    val query = event.queryParam
                    if(query.isEmpty()){
                            setState { copy(filteredCats = listOfCats) }
                            return@collect
                    }
                    var cats = state.value.listOfCats

                    cats = cats.filter { cat->
                        cat.name.contains(query,ignoreCase = true)
                    }
                    setState { copy(filteredCats = cats) }
                }
            }
        }
    }

    private fun fetchCats() {

        viewModelScope.launch {
            val cachedCats = withContext(Dispatchers.IO) {
                database.catDao().getAllCats()
            }
            setState { copy(listOfCats = cachedCats, filteredCats = cachedCats) }

            try{
                repository.fetchAllCats()                // ažurira Room
                val updatedCats = withContext(Dispatchers.IO) {
                    database.catDao().getAllCats()       // ponovo čitamo posle sync‑a
                }
                setState { copy(listOfCats = updatedCats, filteredCats = updatedCats) }
            }catch (error: Exception){
                error.printStackTrace()
            }

        }
    }



}