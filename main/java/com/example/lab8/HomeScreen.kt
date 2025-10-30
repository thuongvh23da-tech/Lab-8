// File: app/src/main/java/com/example/lab8login/HomeScreen.kt
package com.example.lab8

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.google.firebase.auth.FirebaseAuth

@Composable
fun HomeScreen(navController: NavController) {
    val auth = FirebaseAuth.getInstance()
    val user = auth.currentUser

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.Center) {
        Text("Chào mừng, ${user?.email ?: "Người dùng"}", style = MaterialTheme.typography.h6)
        Spacer(modifier = Modifier.height(12.dp))

        Button(onClick = {
            auth.signOut()
            navController.navigate(Routes.SignIn.route) {
                popUpTo(Routes.Home.route) { inclusive = true }
            }
        }, modifier = Modifier.fillMaxWidth()) {
            Text("Đăng xuất")
        }
    }
}
