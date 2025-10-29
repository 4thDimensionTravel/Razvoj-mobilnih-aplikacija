package com.raf.ispit.rmaKol.catalogue.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.raf.ispit.R
import com.raf.ispit.rmaKol.catalogue.event.CatalogueEvent
import com.raf.ispit.rmaKol.catalogue.state.CatsState
import com.raf.ispit.rmaKol.catalogue.viewmodel.CatsViewModel
import com.raf.ispit.rmaKol.database.entities.CatDetails
import com.raf.ispit.rmaKol.database.entities.CatImage
import com.raf.ispit.rmaKol.database.entities.CatWeight
import com.raf.ispit.rmaKol.ui.theme.Dimenzije

fun NavGraphBuilder.cats(
    route: String,
    navController: NavController,
) = composable(route = route)
{
    val catsVM = hiltViewModel<CatsViewModel>()
    val state by catsVM.state.collectAsState()

    CatsScreen(
        state,
        navController = navController,
        eventPubilsher = {
            catsVM.setEvent(it)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CatsScreen(
    state: CatsState,
    navController: NavController,
    eventPubilsher: (CatalogueEvent) ->Unit
){
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = {
                Text(text = "Breeds List Screen")})
            Column(modifier = Modifier
                    .padding(top = 45.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                var searchQuery by remember {
                    mutableStateOf("")
                }
                SearchBar(
                    query = searchQuery,
                    onQueryChange = {
                        searchQuery = it
                    }
                    , onSearch = {
                        eventPubilsher(CatalogueEvent.SearchEvent(searchQuery))
                    }
                    , active = false
                    , onActiveChange = {},
                    leadingIcon = {
                        Icon(Icons.Filled.Search,
                            contentDescription = "Search button")
                    }) {
                }
            }

        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .padding(paddingValues)
                .padding(top = 10.dp, bottom = 10.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(space = 10.dp)
        ) {
            items(state.filteredCats.size){ cat ->
                ElevatedCard(
                    onClick = {
                        navController.navigate("catdetails/${state.filteredCats[cat].id}")
                    },
                    elevation = CardDefaults.elevatedCardElevation(5.dp,5.dp,5.dp,5.dp,5.dp,5.dp),
                    modifier = Modifier
                        .width(370.dp)
                        .wrapContentHeight()
                ) {
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        AsyncImage(model = state.filteredCats[cat].image.url
                            , contentDescription = "catPhoto",
                            placeholder = painterResource(id = R.drawable.mackaplaceholder), // ako slika kasni sa ucitavanjem ide
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(height = 200.dp, width = 400.dp)
                        )
                        Text(
                            text = "Name of the cat: ${state.filteredCats[cat].name}",
                            modifier = Modifier.padding(top = Dimenzije.PaddingSmall, start = Dimenzije.PaddingSmall),
                            style = MaterialTheme.typography.bodyLarge
                        )

                        Text(
                            text = "Alias: ${state.filteredCats[cat].alias}",
                            modifier = Modifier.padding(top = Dimenzije.PaddingSmall, start = Dimenzije.PaddingSmall),
                            style = MaterialTheme.typography.bodyLarge
                        )

                        var opis: String
                        if(state.filteredCats[cat].description.length > 250){
                            opis = state.filteredCats[cat].description.substring(0,250)

                            opis+="..."
                            Text(text = opis,
                                modifier = Modifier.padding(top = 5.dp, start = 4.dp))
                        }
                        else{
                            Text(text = state.filteredCats[cat].description,
                                modifier = Modifier.padding(top = 5.dp, start = 4.dp))
                        }

                        FlowRow(modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                            ){
                                ChipItem(label = "Adaptability: ${state.filteredCats[cat].adaptability}")
                                ChipItem(label = "Child Friendly: ${state.filteredCats[cat].childFriendly}")
                                ChipItem(label = "Dog Friendly: ${state.filteredCats[cat].dogFfriendly}")
                                ChipItem(label = "Energy Level: ${state.filteredCats[cat].energyLevel}")
                                ChipItem(label = "Grooming: ${state.filteredCats[cat].grooming}")
                        }

//                        Text(text = "Atributes: ${state.filteredCats[cat].atributes}",
//                            modifier = Modifier.padding(top = 5.dp, start = 4.dp),
//                            fontFamily = BonaNova,
//                            fontSize = TextUnit(18F, TextUnitType.Sp)
//                        )


                    }

                }
            }
        }
    }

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

@Preview //Koristi se da bi se neki composable u Preview
@Composable
fun PreviewCatsScreen(){
    CatsScreen(CatsState(listOfCats = listOf(CatDetails(
        "",
        "Abys",
        "The Abyssinian is a breed...",
        "Ethiopia",
        "Active, Curious, Playful",
        "9-15 years",
        "Abys",
        CatWeight("",""),
        CatImage("","",0,0,""),
        0,0,0,0,0,0,
        "",
    ))), navController = rememberNavController(), eventPubilsher = {})
}