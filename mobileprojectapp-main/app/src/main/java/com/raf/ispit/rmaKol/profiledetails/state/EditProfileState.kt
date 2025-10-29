package com.raf.ispit.rmaKol.profiledetails.state

import com.raf.ispit.rmaKol.login.userstore.UserData

data class EditProfileState (
    val userDetails: UserData = UserData.EMPTY,
    val isError: Boolean = false,
    val emailValid: Boolean = true,
    val navigate: Boolean = false,
)