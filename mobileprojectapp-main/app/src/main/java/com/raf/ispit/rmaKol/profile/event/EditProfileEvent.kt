package com.raf.ispit.rmaKol.profile.event

import com.raf.ispit.rmaKol.login.userstore.UserData

sealed class EditProfileEvent {

    data class ChangeDetails(
        val userDetails: UserData
    ) : EditProfileEvent()
}