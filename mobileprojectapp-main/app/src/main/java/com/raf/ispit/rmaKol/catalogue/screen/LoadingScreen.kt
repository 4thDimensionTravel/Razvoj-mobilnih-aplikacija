package com.raf.ispit.rmaKol.catalogue.screen

import androidx.compose.runtime.State
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.raf.ispit.rmaKol.home.mockscreen.viewmodel.LoadinViewModel
import com.raf.ispit.rmaKol.login.userstore.UserData

fun NavGraphBuilder.loading(
    route : String,
    navController: NavController,
    userState: State<UserData>
) = composable(route = route){ //dodaje se nova ruta i vezuje se za UI logiku

    //val loadingVM = hiltViewModel<LoadinViewModel>()

    if(userState.value == UserData.EMPTY){
        navController.navigate(route = "login")
    }
    else{
        navController.navigate(route = "cats")
    }
}
