package com.raf.ispit.rmaKol.profiledetails.screen


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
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
import com.raf.ispit.rmaKol.profile.event.EditProfileEvent
import com.raf.ispit.rmaKol.profiledetails.state.EditProfileState
import com.raf.ispit.rmaKol.profiledetails.viewmodel.EditProfileVM

fun NavGraphBuilder.edit(
    route: String,
    navController: NavController
) = composable(route = route){

    val editVM = hiltViewModel<EditProfileVM>()

    val state by editVM.state.collectAsState()

    EditProfileScreen(
        state = state,
        eventPublisher = {
            editVM.setEvent(it)
        },
        navController
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    state: EditProfileState,
    eventPublisher: (EditProfileEvent) -> Unit,
    navController: NavController
){
    
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text(text = "Edit your profile",
                modifier = Modifier
                    .systemBarsPadding()
                    .padding(top = 5.dp, start = 5.dp),
                fontSize = TextUnit(30F, TextUnitType.Sp)) })

        }
    ) { paddingValues ->

        var fname by remember { mutableStateOf(state.userDetails.name) }
        var lname by remember { mutableStateOf(state.userDetails.surname) }
        var email by remember { mutableStateOf(state.userDetails.email) }
        var username by remember { mutableStateOf(state.userDetails.username) }

        Column(modifier = Modifier
            .padding(paddingValues)
            .padding(top = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Column(modifier = Modifier.padding(start = 10.dp)) {
                MakeEditTextField(fname, text = "First Name", state, chaningVariable = {fname = it})
            }
            Column(modifier = Modifier.padding(start = 10.dp)) {
                MakeEditTextField(lname, text = "Last Name", state, chaningVariable = {lname = it})
            }
            Column(modifier = Modifier.padding(start = 10.dp)) {
                MakeEditTextField(email, text = "Email", state, chaningVariable = {email = it})
            }
            Column(modifier = Modifier.padding(start = 10.dp)) {
                MakeEditTextField(username, text = "Username", state, chaningVariable = {username = it})
            }

            Button(onClick = {
                eventPublisher(EditProfileEvent.ChangeDetails(UserData(name = fname,surname = lname,
                    email=email,username=username)))
            }) {
                Text(text = "Confirm changes")
            }
            if(state.navigate)
                navController.navigate("profile")
        }
    }
}

@Composable
private fun MakeEditTextField(
    fname: String,
    text: String,
    state: EditProfileState,
    chaningVariable: (String) -> Unit
) {
    Text(text = text)
    TextField(
        value = fname,
        onValueChange = chaningVariable,
        modifier = Modifier.padding(top = 5.dp),
        textStyle = TextStyle(
            fontSize = TextUnit(20F, TextUnitType.Sp),
            fontWeight = FontWeight.W400
        ),
        supportingText = {
            if (state.isError)
                Text(text = "Please fill field correctly!")
        },
        isError = state.isError,
    )
}

@Composable
@Preview
fun PreviewEdit(){
    EditProfileScreen(
        state = EditProfileState(),
        eventPublisher = {},
        navController = rememberNavController()
    )
}
