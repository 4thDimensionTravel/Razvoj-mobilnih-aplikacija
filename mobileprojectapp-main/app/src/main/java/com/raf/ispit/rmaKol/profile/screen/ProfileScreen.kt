package com.raf.ispit.rmaKol.profile.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.raf.ispit.rmaKol.login.userstore.UserData
import com.raf.ispit.rmaKol.profile.state.ProfileState
import com.raf.ispit.rmaKol.profile.viewmodel.ProfileViewModel
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter

fun NavGraphBuilder.profile(
    route: String,
    navController: NavController,
) = composable(route = route){

    val pvm = hiltViewModel<ProfileViewModel>()

    val userDetails by pvm.state.collectAsState()

    ProfileScreen(state = userDetails,
        navController)

}

@SuppressLint("SimpleDateFormat")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    state: ProfileState,
    navController: NavController
){
    Scaffold(
        modifier = Modifier
            .navigationBarsPadding()
            .systemBarsPadding(),
        topBar = {
            CenterAlignedTopAppBar(title = { Text(text = "Details about profile") })
            
        },
    ) { paddingValues ->
        Column(modifier = Modifier
            .padding(paddingValues)
            .padding(top = 20.dp),
            verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Detail("Username",state.userDetails.username)
            Detail("First Name",state.userDetails.name)
            Detail("Last Name",state.userDetails.surname)
            Detail("Email",state.userDetails.email)

            Button(onClick = {
                navController.navigate("edit")
            },
                modifier = Modifier.padding(top=10.dp, start = 10.dp)) {
                Text(text = "Edit profile")
            }

            HorizontalDivider()

            LazyColumn(
                modifier = Modifier
                    .padding(top = 10.dp, start = 10.dp)
                    .fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                val dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

                item{
                    Text(text = "Highest score in the world:\n ${state.highestScore.result}" +
                            " at ${LocalDateTime.ofInstant(Instant.ofEpochMilli(state.highestScore.createdAt),
                                ZoneId.of("ECT")).format(dateFormatter)}",
                        fontSize = TextUnit(20F, TextUnitType.Sp),
                        modifier = Modifier.padding(bottom = 10.dp)
                    )
                    Text(text = "Best ranking in the world: #${state.bestRanking}",
                        fontSize = TextUnit(20F, TextUnitType.Sp),
                        modifier = Modifier.padding(bottom = 10.dp))
                    Text(text = "Past results:",
                        fontSize = TextUnit(20F, TextUnitType.Sp))
                }

                items(state.allResults.size){

                    val date = LocalDateTime.ofInstant(
                        Instant.ofEpochMilli(state.allResults[it].createdAt), ZoneId.of("ECT")).format(dateFormatter)

                    Text(text = "Result: ${state.allResults[it].result}  $date")
                }
            }
        }
    }
}
@Composable
private fun Detail(
    text: String,
    valueOfField: String,
) {
    Column(modifier = Modifier.padding(start = 10.dp)) {
        Text(text = text)
        TextField(
            value = valueOfField,
            onValueChange = {},
            modifier = Modifier.padding(top = 5.dp),
            textStyle = TextStyle(
                fontSize = TextUnit(20F, TextUnitType.Sp),
                fontWeight = FontWeight.W400
            ),
            enabled = false
        )
    }

}

@Composable
@Preview
fun PreviewProfile(){
    ProfileScreen(state = ProfileState(UserData(surname = "Markovic", name = "Todor", email = "tmarkovic10424rn@raf.rs", username = "tosa")), navController = rememberNavController())
}