package com.raf.ispit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.raf.ispit.rmaKol.login.userstore.ProfileDataStore
import com.raf.ispit.rmaKol.navigation.AppNavigation
import com.raf.ispit.rmaKol.ui.theme.MyAppTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @Inject lateinit var userData: ProfileDataStore
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyAppTheme {
                AppNavigation(userData)
            }
        }
    }
}