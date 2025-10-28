package com.example.navigationapp.ui.theme

import FirstScreen
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Navigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screens.FirstScreen.route){
           composable(Screens.FirstScreen.route){
               FirstScreen(navController)
           }
           composable(Screens.SecondScreen.route){
               SecondScreen(navController)
           }
    }
}