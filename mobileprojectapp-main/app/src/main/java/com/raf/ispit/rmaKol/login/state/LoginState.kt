package com.raf.ispit.rmaKol.login.state

data class LoginState(
    val isError: Boolean = false,
    val requiredCheck: Boolean = false,
    val validEmail: Boolean = true,
    val emailCheck: Boolean = false,
    val allGood: Boolean = false,
)