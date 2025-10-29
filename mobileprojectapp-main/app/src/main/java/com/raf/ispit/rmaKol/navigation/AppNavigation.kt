package com.raf.ispit.rmaKol.navigation

import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.raf.ispit.rmaKol.catalogue.screen.cats
import com.raf.ispit.rmaKol.catalogue.screen.loading
import com.raf.ispit.rmaKol.details.screen.catdetails
import com.raf.ispit.rmaKol.gallery.screen.gallery
import com.raf.ispit.rmaKol.pager.screen.pager
import com.raf.ispit.rmaKol.leaderboard.screen.leaderboard
import com.raf.ispit.rmaKol.login.screen.login
import com.raf.ispit.rmaKol.login.userstore.ProfileDataStore
import com.raf.ispit.rmaKol.navigation.bar.NavBar
import com.raf.ispit.rmaKol.profile.screen.profile
import com.raf.ispit.rmaKol.profiledetails.screen.edit


@Composable
fun AppNavigation(userStore: ProfileDataStore){
    val navController = rememberNavController() //cuva navigaciju izmedju ekrana
    val userState = userStore.profileData.collectAsState()

    
    Scaffold(
        modifier = Modifier
            .navigationBarsPadding()
            .systemBarsPadding(),
        bottomBar = {
            NavBar(navController = navController)
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = "loading",
            modifier = Modifier.padding(paddingValues)
        ){

            loading(route = "loading",
                navController = navController,
                userState = userState)

            login(route = "login",
                navController = navController)

            profile(route = "profile",
                navController = navController)

            edit(route = "edit",
                navController = navController)

            cats(route = "cats",
                navController = navController)

            catdetails(
                route = "catdetails/{catsid}",
                navController = navController,
                arguments = listOf(navArgument(name = "catsid") {
                    this.nullable = false
                    type = NavType.StringType
                })
            )

            gallery(
                route = "gallery/{catsid}",
                navController = navController,
                arguments = listOf(navArgument(name = "catsid"){
                    this.nullable = false
                    type = NavType.StringType

                })
            )

            pager(
                route = "pager/{catid}/{cindex}",
                navController = navController,
                arguments = listOf(navArgument(name = "catid"){
                    this.nullable = false
                    type = NavType.StringType
                }, navArgument(name = "cindex"){
                    this.nullable = false
                    type= NavType.IntType
                })
            )

            leaderboard(route = "leaderboard")

        }    
    }
    

}