package com.raf.ispit.rmaKol.navigation.bar

import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.raf.ispit.R
import com.raf.ispit.rmaKol.navigation.bar.events.NavBarEvent
import com.raf.ispit.rmaKol.navigation.bar.viewmodel.NavBarVM


@Composable
fun NavBar(navController: NavController?){
    val navVm =  hiltViewModel<NavBarVM>()

    val selectedState = navVm.state.collectAsState()

    NavBar(
        selectedState = selectedState.value,
        eventPublisher = {
            navVm.setEvent(it)
        },
        navController = navController
    )

}

@Composable
fun NavBar(
    selectedState : SelectState,
    eventPublisher : (NavBarEvent) -> Unit,
    navController: NavController?
){
    Surface {
        NavBarCreation(selectedState,navController,eventPublisher)
    }
}

@Composable
private fun NavBarCreation(selectedState: SelectState,
                           navController: NavController?,
                           eventPublisher: (NavBarEvent) -> Unit) {
    NavigationBar(
        containerColor = Color.Transparent,
        tonalElevation = 0.dp,
        modifier = Modifier.navigationBarsPadding()
    ) {
        NavigationBarItem(selected = selectedState.cats,
            onClick = {
                navController?.navigate(route = "cats")
                eventPublisher(NavBarEvent.ClickedOnBar(profile = false, cats = true,leaderboard = false))
            },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.cat),
                    contentDescription = "",
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(text = "Cats")
            },
            enabled = selectedState.enabledLogin)
        NavigationBarItem(selected = selectedState.leaderboard,
            onClick = {
                navController?.navigate(route = "leaderboard")
                eventPublisher(NavBarEvent.ClickedOnBar(profile = false, cats = false,leaderboard = true))
            },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.podium),
                    contentDescription = "",
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(text = "Leaderboard")
            },
            enabled = selectedState.enabledLogin)

        NavigationBarItem(selected = selectedState.profile,
            onClick = {
                navController?.navigate(route = "profile")
                eventPublisher(NavBarEvent.ClickedOnBar(profile = true, cats = false,leaderboard = false))
            },
            icon = {
                Icon(
                    painter = painterResource(id = R.drawable.profile),
                    contentDescription = "",
                    modifier = Modifier.size(24.dp)
                )
            },
            label = {
                Text(text = "Profile")
            },
            enabled = selectedState.enabledLogin)
    }
}

@Composable
@Preview
fun NavBarPreview(){
    NavBar(selectedState = SelectState(profile = false, cats = true, leaderboard = false), eventPublisher = {}, navController = null)
}