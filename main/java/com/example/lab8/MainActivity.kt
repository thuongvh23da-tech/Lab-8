// File: app/src/main/java/com/example/lab8login/MainActivity.kt
package com.example.lab8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.google.firebase.FirebaseApp
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.ui.tooling.preview.Preview

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        setContent {
            App()
        }
    }
}

@Composable
fun App() {
    val navController = rememberNavController()
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Lab8 - Firebase Auth") })
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.SignIn.route
        ) {
            composable(Routes.SignIn.route) {
                SignInScreen(navController)
            }
            composable(Routes.SignUp.route) {
                SignUpScreen(navController)
            }
            composable(Routes.Home.route) {
                HomeScreen(navController)
            }
        }
    }
}

sealed class Routes(val route: String) {
    object SignIn : Routes("signin")
    object SignUp : Routes("signup")
    object Home : Routes("home")
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    App()
}
