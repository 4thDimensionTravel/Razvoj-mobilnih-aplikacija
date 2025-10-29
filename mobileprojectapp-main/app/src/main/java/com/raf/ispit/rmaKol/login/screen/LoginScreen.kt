package com.raf.ispit.rmaKol.login.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.TextUnitType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.raf.ispit.rmaKol.login.event.LoginEvent
import com.raf.ispit.rmaKol.login.state.LoginState
import com.raf.ispit.rmaKol.login.viewmodel.LoginViewModel
import com.raf.ispit.rmaKol.ui.theme.Oswald

fun NavGraphBuilder.login(
    route: String,
    navController: NavController
) = composable(route = route){
    val loginVM : LoginViewModel = hiltViewModel()
    val state by loginVM.state.collectAsState()

    LoginScreen(
        state,
        eventPublisher = {
            loginVM.setEvent(it)
        },
        navController
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    state: LoginState,
    eventPublisher: (LoginEvent) -> Unit,
    navController: NavController
    ) {

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = {
                Text(text = "Welcome to the Cat Quiz!")
            })
        }, content = { paddingValues ->
            var username by remember { mutableStateOf("") }
            var name by remember { mutableStateOf("") }
            var surname by remember { mutableStateOf("") }
            var email by remember { mutableStateOf("") }
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .padding(top = 50.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
                ) {
                Card(modifier = Modifier
                    .size(450.dp)
                    .padding(start = 20.dp, end = 20.dp),
                    content = {
                        Column(Modifier.fillMaxSize(),
                            horizontalAlignment = Alignment.CenterHorizontally){
                            Text(text = "Please register",
                                fontSize = TextUnit(20F, TextUnitType.Sp),
                                fontFamily = Oswald,
                                modifier = Modifier.padding(bottom = 10.dp,top = 5.dp))
                            OutlinedTextField(
                                value = name,
                                onValueChange = { name = it },
                                placeholder = {
                                    Text(text = "First Name")
                                },
                                label = { Text(text = "First Name",)},
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 15.dp),
                                isError = state.requiredCheck,
                                supportingText = {
                                    Text(text = "*Required")
                                },
                            )
                            OutlinedTextField(
                                value = surname,
                                onValueChange = { surname = it },
                                placeholder = {
                                    Text(text = "Last Name")
                                },
                                label = { Text(text = "Last Name")},
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 15.dp),
                                isError = state.requiredCheck,
                                supportingText = {
                                    Text(text = "*Required")
                                },
                            )
                            OutlinedTextField(
                                value = email,
                                onValueChange = { email = it },
                                placeholder = {
                                    Text(text = "Email")
                                },
                                label = { Text(text = "Email")},
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 15.dp),
                                isError = state.emailCheck,
                                supportingText = {
                                    if(state.validEmail)
                                        Text(text = "*Required")
                                    else
                                        Text(text = "Please put a valid address!")
                                },
                            )
                            OutlinedTextField(
                                value = username,
                                onValueChange = { username = it },
                                placeholder = {
                                    Text(text = "Username")
                                },
                                label = { Text(text = "Username")},
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 15.dp),
                                supportingText = {
                                    Text(text = "*Required")
                                },
                                isError = state.requiredCheck,
                            )
                            if(state.allGood){
                                navController.navigate("loading")
                            }
                            Button(onClick = {
                                eventPublisher(LoginEvent.MakeAUser(username,email,name,surname))

                            }) {
                                Text(text = "Register")
                            }
                        }
                    }
                )
            }


        }
    )
}




@Composable
@Preview
fun LoginPreview(){
    LoginScreen(LoginState(),{}, rememberNavController())
}