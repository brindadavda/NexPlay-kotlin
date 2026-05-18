package com.example.nexplay.core.navigation

import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nexplay.feature.home.HomeRoute

@Composable
fun NexPlayApp() {
    val navController = rememberNavController()
    Scaffold(bottomBar = {
        NavigationBar {
            NavigationBarItem(selected = true, onClick = {}, icon = {}, label = { Text("Home") })
        }
    }) { padding ->
        NavHost(navController = navController, startDestination = "home") {
            composable("home") { HomeRoute() }
        }
    }
}
