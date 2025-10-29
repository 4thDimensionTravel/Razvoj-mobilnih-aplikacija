package com.raf.ispit.rmaKol.login.event

sealed class LoginEvent {

    data class MakeAUser(val username: String, val email: String,
                         val name: String, val surname: String) : LoginEvent()

}