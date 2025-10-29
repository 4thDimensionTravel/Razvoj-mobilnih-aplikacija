package com.raf.ispit.rmaKol.details.screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NamedNavArgument
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.raf.ispit.R
import com.raf.ispit.rmaKol.catalogue.screen.ChipItem
import com.raf.ispit.rmaKol.details.state.CatDetailsState
import com.raf.ispit.rmaKol.details.viewmodel.CatViewModel
import com.raf.ispit.rmaKol.database.entities.CatDetails
import com.raf.ispit.rmaKol.database.entities.CatImage
import com.raf.ispit.rmaKol.database.entities.CatWeight
import com.raf.ispit.rmaKol.ui.theme.NotoSerif

fun NavGraphBuilder.catdetails(
    route: String,
    navController: NavController,
    arguments: List<NamedNavArgument>
) = composable(route = route,
    arguments = arguments){ navBackStackEntry ->
    val catViewModel = hiltViewModel<CatViewModel,CatViewModel.Factory>(
        creationCallback = {factory -> factory.create(catname = navBackStackEntry.arguments?.getString("catsid")!!)  }
    )

    val state by catViewModel.state.collectAsState()

    CatDetailsScreen(
        state = state,
        navController = navController
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatDetailsScreen(
    state: CatDetailsState,
    navController: NavController
){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = {
                Text(text = "Details about ${state.catDetails.name}" ) })
            Column(modifier = Modifier
                .padding(top = 50.dp)
                .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally){
                AsyncImage(
                    model = state.catDetails.image?.url,
                    placeholder = painterResource(id = R.drawable.mackaplaceholder),
                    contentDescription = "catImage",
                    contentScale = ContentScale.Fit,
                    alignment = Alignment.BottomCenter,
                    modifier = Modifier
                        .size(350.dp),
                )
            }
        },
        bottomBar = {

        },
        modifier = Modifier
            .systemBarsPadding()
            .navigationBarsPadding()

    ) { paddingValues ->
        Description(paddingValues, state,navController)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Description(
    paddingValues: PaddingValues,
    state: CatDetailsState,
    navController: NavController
) {
    LazyColumn(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize()
            .padding(top = 10.dp, start = 10.dp)
    ) {
        item {
            Text(
                text = "Description: ${state.catDetails.description}",
                fontSize = TextUnit(20F, TextUnitType.Sp),
                fontFamily = NotoSerif
            )
        }
//        item{
//            Text(
//                text = "Alias: ${state.catDetails.alias}",
//                fontSize = TextUnit(20F, TextUnitType.Sp),
//                fontFamily = NotoSerif
//            )
//        }
        item {
            Text(
                text = "Lifespan: ${state.catDetails.lifespan}",
                fontSize = TextUnit(20F, TextUnitType.Sp),
                fontFamily = NotoSerif
            )
        }
        item {
            Text(
                text = "Origin: ${state.catDetails.country}",
                fontSize = TextUnit(20F, TextUnitType.Sp),
                fontFamily = NotoSerif
            )
        }
        item {
            Text(
                text = "Attributes: ${state.catDetails.attributes}",
                fontSize = TextUnit(20F, TextUnitType.Sp),
                fontFamily = NotoSerif
            )
        }
        item {
            Text(
                text = "Lifespan: ${state.catDetails.lifespan}",
                fontSize = TextUnit(20F, TextUnitType.Sp),
                fontFamily = NotoSerif
            )
        }
        item {
            Text(
                text = "Average weight: ${state.catDetails.weight?.metric} kg",
                fontSize = TextUnit(20F, TextUnitType.Sp),
                fontFamily = NotoSerif
            )
        }
        item {
            Text(
                text = "Rarity: ${state.catDetails.rare}",
                fontSize = TextUnit(20F, TextUnitType.Sp),
                fontFamily = NotoSerif
            )
        }
        item{
            FlowRow(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
                ChipItem(label = "Adaptability: ${state.catDetails.adaptability}")
                ChipItem(label = "Child Friendly: ${state.catDetails.childFriendly}")
                ChipItem(label = "Dog Friendly: ${state.catDetails.dogFfriendly}")
                ChipItem(label = "Energy Level: ${state.catDetails.energyLevel}")
                ChipItem(label = "Grooming: ${state.catDetails.grooming}")
            }
        }

        item {
            FlowRow(modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ){
                Button(
                    onClick = {
                        navController.navigate("gallery/${state.catDetails.id}")
                    },
                    modifier = Modifier.padding(top = 10.dp, bottom = 10.dp)
                ) {
                    Text(text = "Gallery")
                }

                val wikiUrl = state.catDetails.wikipedia
                val context = LocalContext.current
                Button(
                    onClick = {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(wikiUrl))
                        try {
                            context.startActivity(intent)
                        } catch (e: Exception) {
                            System.out.print("Opet nesto puca, Lol :(")
                        }
                    },
                    modifier = Modifier.padding(top = 10.dp, bottom = 10.dp)
                ) {
                    Text(text = "Wiki")
                }
            }
        }
    }
}




@Preview
@Composable
fun PreviewCatDetials(){
    CatDetailsScreen(state = CatDetailsState(catDetails = CatDetails(name = "Abys",  description = "Lorem ipsum",
        weight = CatWeight(imperial = "10-20", metric = "10-20"), lifespan = "12-14", attributes = "", id = "",
        image = CatImage(url = "", id = "", catid = "abys", width = 0, height = 0),
      //  atributes = Atributes(adaptability = 0, childFriendly = 0, dogFfriendly = 0, energyLevel = 0, grooming = 0),
        rare = 0, adaptability = 0, childFriendly = 0, dogFfriendly = 0, energyLevel = 0, grooming = 0,
        country = "Brazil", alias = "", wikipedia = "",
    )), navController = rememberNavController())
}

@Composable
fun ChipItem(label: String) {
    AssistChip(
        onClick = {},
        label = { Text(label) },
        modifier = Modifier
            .height(IntrinsicSize.Min),
        colors = AssistChipDefaults.assistChipColors()
    )
}

