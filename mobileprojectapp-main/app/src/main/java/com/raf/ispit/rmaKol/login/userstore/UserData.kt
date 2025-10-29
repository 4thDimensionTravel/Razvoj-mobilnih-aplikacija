package com.raf.ispit.rmaKol.login.userstore

import kotlinx.serialization.Serializable

@Serializable // Anotacija koja se koristi za serializaciju tj. pretvaranje iz UserData u JSON i obrnuto
data class UserData(
    val name: String,
    val surname: String,
    val email: String,
    val username: String
){
    companion object {
        val EMPTY = UserData(name = "", surname = "" , email = "" , username = "")
    }
}

