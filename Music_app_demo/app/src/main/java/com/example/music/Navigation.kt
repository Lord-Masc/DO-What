package com.example.music

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.music.ui.theme.AccountView
import com.example.music.ui.theme.SubscriptionView

@Composable
fun Navigation(
    navController: NavController,
    viewModel: MainViewModel,
    pd: PaddingValues
){
    NavHost(navController = navController as NavHostController ,
        startDestination = Screen.DrawerScreen.Account.route,modifier = Modifier.padding(pd)
    ){
        composable(Screen.DrawerScreen.Account.route){
            AccountView()
        }
        composable(Screen.DrawerScreen.Subscription.route){
            SubscriptionView()
        }
        composable(Screen.DrawerScreen.AddAccount.route){
            Login_Signup()
        }
    }
}
