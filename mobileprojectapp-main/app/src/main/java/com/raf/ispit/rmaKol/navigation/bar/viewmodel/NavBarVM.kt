package com.raf.ispit.rmaKol.navigation.bar.viewmodel


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.login.userstore.ProfileDataStore
import com.raf.ispit.rmaKol.login.userstore.UserData
import com.raf.ispit.rmaKol.navigation.bar.SelectState
import com.raf.ispit.rmaKol.navigation.bar.events.NavBarEvent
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
class NavBarVM @Inject constructor(
    private val userData: ProfileDataStore
) : ViewModel() {

    private val _state = MutableStateFlow(SelectState())

    val state = _state.asStateFlow()

    private val events = MutableSharedFlow<NavBarEvent>()
    fun setEvent(event: NavBarEvent) = viewModelScope.launch { events.emit(event) }

    private fun updateState(reducer: SelectState.() -> SelectState) = _state.getAndUpdate(reducer)

    init{
        setEnabled()

        observeEvents()
    }

    private fun setEnabled() {
        viewModelScope.launch {
            val stateOfData = withContext(Dispatchers.IO){
                while(userData.profileData.value == UserData.EMPTY){
                    updateState { copy(enabledLogin = false) }
                }
                updateState { copy(enabledLogin = true) }
            }
        }
    }

    private fun observeEvents(){
        viewModelScope.launch {
            events.collect(){
                when(it){
                    is NavBarEvent.ClickedOnBar -> {
                        updateState { copy(profile=it.profile, cats = it.cats, leaderboard = it.leaderboard) }
                    }
                }
            }
        }
    }
}