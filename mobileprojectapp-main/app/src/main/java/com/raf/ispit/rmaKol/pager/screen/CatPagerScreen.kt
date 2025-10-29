package com.raf.ispit.rmaKol.pager.screen

import android.util.Log
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import coil.compose.AsyncImage
import com.raf.ispit.R
import com.raf.ispit.rmaKol.pager.state.CatPagerState
import com.raf.ispit.rmaKol.pager.viewmodel.CatViewModel
import com.raf.ispit.rmaKol.database.entities.CatImage

fun NavGraphBuilder.pager(
    route: String,
    navController: NavController,
    arguments: List<NamedNavArgument>
) = composable(
    route = route,
    arguments = arguments
) { navBackStackEntry ->

    val pagerVM = hiltViewModel<CatViewModel,CatViewModel.Factory>(
        creationCallback = {factory -> factory.create(navBackStackEntry.arguments?.getString("catid")!!,
            navBackStackEntry.arguments?.getInt("cindex")!!)}
    )

    val state by pagerVM.state.collectAsState()

    CatPagerScreen(
        state
    )

}


@OptIn(ExperimentalFoundationApi::class, ExperimentalMaterial3Api::class)
@Composable
fun CatPagerScreen(
    state: CatPagerState
){
    val pageState = rememberPagerState(
        pageCount = { state.images.size },
        initialPage = state.initialIndex
    )

    Scaffold(
        modifier = Modifier
            .systemBarsPadding()
            .navigationBarsPadding(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Slika ${pageState.currentPage + 1} / ${state.images.size}"
                    )
                }
            )
        },
        bottomBar = {

        }
    ) { paddingValues ->
        Log.d("STATE","${state.initialIndex}")
        val pageState = rememberPagerState(
            pageCount = {
                state.images.size
            },
            initialPage = state.initialIndex
        )
        HorizontalPager(state = pageState,
            contentPadding = paddingValues,
            modifier = Modifier.fillMaxSize()) { pageIndex ->
            val cat = state.images[pageIndex]
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ){
                AsyncImage(model = cat.url,
                    placeholder = painterResource(id = R.drawable.mackaplaceholder),
                    contentDescription = "catimage",
                    modifier = Modifier.fillMaxSize())
            }

        }
    }

}


@Preview
@Composable
fun PreviewPager(){
    CatPagerScreen(CatPagerState(images = listOf(CatImage("","",0,0,""))))
}

