package com.raf.ispit.rmaKol.leaderboard.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.raf.ispit.rmaKol.database.entities.LeaderboardDetails
import com.raf.ispit.rmaKol.leaderboard.state.LeaderBoardState
import com.raf.ispit.rmaKol.leaderboard.viewmodel.LeaderboardViewModel

fun NavGraphBuilder.leaderboard(
    route:String
) = composable(route = route){

    val leaderVM = hiltViewModel<LeaderboardViewModel>()

    val state by leaderVM.state.collectAsState()

    LeaderBoardScreen(
        state
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaderBoardScreen(
    state: LeaderBoardState
){

    Scaffold(
        modifier = Modifier
            .systemBarsPadding()
            .navigationBarsPadding(),
        topBar = {
            CenterAlignedTopAppBar(title = { Text(text = "Global leaderboard") })
        },
        bottomBar = {

        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues)
        ) {
            item {
                Row(modifier = Modifier
                    .fillMaxSize(),
                    horizontalArrangement = Arrangement.SpaceAround) {
                    Text(text = "Rank ")
                    Text(text = "Nickname ")
                    Text(text = "Score", modifier = Modifier.padding(start=15.dp))
                    Text(text = "Tries")
                }
            }
            state.scores.forEachIndexed { index,it ->
                item{
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(top = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceEvenly
                    ) {
                        Text(text = "${index+1}")
                        Text(text = it.nickname)
                        Text(text = "${it.result}")
                        Text(text = "${state.numOfPlays[it.nickname]}")
                    }
                }

                item{
                    HorizontalDivider(modifier = Modifier.padding(top = 5.dp))
                }
            }
        }
    }

}


@Preview
@Composable
fun LeaderBoardPreview(){
    LeaderBoardScreen(LeaderBoardState(scores = listOf(LeaderboardDetails.EMPTY), numOfPlays = mapOf("Santa" to 30)
    ))
}