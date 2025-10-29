package com.raf.ispit.rmaKol.gallery.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.raf.ispit.R
import com.raf.ispit.rmaKol.gallery.state.CatGalleryState
import com.raf.ispit.rmaKol.gallery.viewmodel.CatGalleryVM
import com.raf.ispit.rmaKol.database.entities.CatImage

fun NavGraphBuilder.gallery(
    route: String,
    navController: NavController,
    arguments : List<NamedNavArgument>
) = composable(
    route = route,
    arguments = arguments
){ navBackStackEntry ->

    val galleryVM = hiltViewModel<CatGalleryVM, CatGalleryVM.Factory>(
        creationCallback = {factory -> factory.create(navBackStackEntry.arguments?.getString("catsid")!!)}
    )

    val state by galleryVM.state.collectAsState()

    CatGalleryScreen(
        state = state,
        navController
    )
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatGalleryScreen(
    state: CatGalleryState,
    navController: NavController
){
    Scaffold(
        modifier = Modifier
            .navigationBarsPadding()
            .systemBarsPadding(),
        topBar = {
            CenterAlignedTopAppBar(title = { Text(text = "Gallery of this cat")})
        },
        
        bottomBar = {

        }
    ) { paddingValues ->
        LazyVerticalGrid(columns = GridCells.Adaptive(minSize = 128.dp), modifier = Modifier.padding(paddingValues),) {
            items(state.photos.size){ index ->
                    AsyncImage(
                        model = state.photos[index].url,
                        placeholder = painterResource(id = R.drawable.mackaplaceholder),
                        contentDescription = "catimage",
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier
                            .size(150.dp)
                            .clickable {
                                navController.navigate("pager/${state.photos[index].catid}/$index")
                            }
                    )
           }
        }
        
    }
    
}


@Preview
@Composable
fun CatGalleryPreview(){
    CatGalleryScreen(CatGalleryState(listOf(CatImage("","Abys",1,1,"")
        ,CatImage("","",1,1,""),CatImage("","",1,1,""),CatImage("","",1,1,""))),
        rememberNavController())
}