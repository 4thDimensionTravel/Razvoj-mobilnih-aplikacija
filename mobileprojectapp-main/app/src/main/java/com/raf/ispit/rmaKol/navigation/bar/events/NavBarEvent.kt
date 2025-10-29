package com.raf.ispit.rmaKol.navigation.bar.events

sealed class NavBarEvent {
    data class ClickedOnBar(
        val profile: Boolean,
        val cats: Boolean,
        val leaderboard: Boolean,
    ) : NavBarEvent()
}