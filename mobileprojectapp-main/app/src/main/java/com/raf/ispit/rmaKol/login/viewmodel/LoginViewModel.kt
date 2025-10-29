package com.raf.ispit.rmaKol.login.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.raf.ispit.rmaKol.login.event.LoginEvent
import com.raf.ispit.rmaKol.login.state.LoginState
import com.raf.ispit.rmaKol.login.userstore.ProfileDataStore
import com.raf.ispit.rmaKol.login.userstore.UserData
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.getAndUpdate
import kotlinx.coroutines.launch
import org.apache.commons.validator.routines.EmailValidator
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
   //private val userData: UserStore
    private val profileData: ProfileDataStore
): ViewModel(){

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()
    private fun setState(reducer: LoginState.() -> LoginState) = _state.getAndUpdate(reducer)

    private val events = MutableSharedFlow<LoginEvent>()
    fun setEvent(event: LoginEvent) = viewModelScope.launch { events.emit(event) }


    init{
        observeEvents()
    }

    private fun observeEvents() {
        viewModelScope.launch {
            events.collect(){
                when(it){
                    is LoginEvent.MakeAUser -> {
                        if(it.name.isEmpty() || it.surname.isEmpty() || it.username.isEmpty()){
                            setState { copy(requiredCheck = true) }

                            if(!EmailValidator.getInstance().isValid(it.email)){
                                setState { copy(validEmail = false, emailCheck = true) }
                            }
                            else{
                                setState { copy(validEmail = true, emailCheck = false) }
                            }
                        }
                        else{
                            setState { copy(requiredCheck = false, validEmail = true, allGood = true) }
                            val userData = UserData(it.name,it.surname,it.email,it.username)
                            profileData.updateProfileData(userData)
                            Log.d("UserDATA","User = ${profileData.profileData.value}")
                        }
                    }
                }
            }
        }
    }

}
