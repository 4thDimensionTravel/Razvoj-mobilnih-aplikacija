package com.raf.ispit.rmaKol.navigation.bar


data class SelectState (
    val profile: Boolean = false,
    val cats: Boolean = true,
    val leaderboard: Boolean = false,
    val enabledLogin: Boolean = false,
)