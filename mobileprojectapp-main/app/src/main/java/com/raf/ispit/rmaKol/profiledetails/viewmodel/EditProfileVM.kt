package com.raf.ispit.rmaKol.profiledetails.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.login.userstore.ProfileDataStore
import com.raf.ispit.rmaKol.profile.event.EditProfileEvent
import com.raf.ispit.rmaKol.profiledetails.state.EditProfileState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.launch
import org.apache.commons.validator.routines.EmailValidator
import javax.inject.Inject

@HiltViewModel
class EditProfileVM @Inject constructor(
    private val userData: ProfileDataStore
) : ViewModel() {

    private val _state = MutableStateFlow(EditProfileState())

    val state = _state.asStateFlow()

    private fun setState(reducer: EditProfileState.() -> EditProfileState) = _state.getAndUpdate(reducer)

    private val events = MutableSharedFlow<EditProfileEvent>()
    fun setEvent(event: EditProfileEvent) = viewModelScope.launch { events.emit(event) }

    init{
        setState { copy(userDetails = userData.profileData.value) }
        observeEvents()
    }

    private fun observeEvents() {
        viewModelScope.launch {
            events.collect(){
                when(it){
                    is EditProfileEvent.ChangeDetails -> {
                        if(it.userDetails.name.isEmpty() || it.userDetails.surname.isEmpty() || it.userDetails.username.isEmpty()){
                            if(!EmailValidator.getInstance().isValid(it.userDetails.email)){
                                setState { copy(emailValid = false) }
                            }
                            setState { copy(isError = true, navigate = false) }
                            return@collect
                        }

                        if(!EmailValidator.getInstance().isValid(it.userDetails.email)){
                            setState { copy(emailValid = false, navigate = false) }
                            return@collect
                        }

                        setState { copy(navigate = true) }

                        userData.updateProfileData(it.userDetails)
                    }
                }
            }
        }
    }

}