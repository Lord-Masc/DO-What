package com.example.navigationapp.ui.theme

sealed class Screens( val route: String) {
    object FirstScreen : Screens(route = "firstScreen")
    object SecondScreen: Screens(route = "secondScreen")
}