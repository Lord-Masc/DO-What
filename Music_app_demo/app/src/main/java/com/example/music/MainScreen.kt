package com.example.music

import android.R.attr.navigationIcon
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.getValue
import androidx.compose.material.FloatingActionButton
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.ScaffoldState
import androidx.compose.material.Scaffold
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.rememberScaffoldState
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.launch

@Composable
fun MainScreen() {

    val scaffoldState: ScaffoldState = rememberScaffoldState()
    val scope = rememberCoroutineScope()


    // Allow us to find out on which "View" we current we are
    val controller:NavHostController = rememberNavController()
    val navBackStackEntry by controller.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val viewModel: MainViewModel = viewModel()
    val currentScreen = remember {
        viewModel.currentScreen.value
    }

    val title = remember {

        mutableStateOf(currentScreen.title)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = title.value, fontSize = 20.sp) },
                navigationIcon = {
                    IconButton(onClick = {
                        // Handle navigation icon click here
                       scope.launch{
                           scaffoldState.drawerState.open()

                       }
                    }) {
                        Icon(
                            painter = painterResource(id = R.drawable.customer_image),
                            contentDescription = "Profile"
                        )
                    }
                }
            )
        },
        scaffoldState  = scaffoldState,
        drawerContent = {
            LazyColumn (modifier = Modifier.padding(16.dp)){
                items(ScreenInDrawer){
                    item->
                    DrawerItem(selected = currentRoute == item.dRoute, item = item) {
                        scope.launch{
                            scaffoldState.drawerState.close()

                        }
//                        controller.navigate(item.dRoute)
//                        if(item.dRoute == "add_account"){
//
//                        }else{
                            controller.navigate(item.dRoute)
                            viewModel.currentScreen.value = item
                            title.value = item.dTitle
//                        }
                    }
                }
            }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                // todo pause the music for few second
            },
                modifier = Modifier
                     // Choose corner (can be TopStart, BottomStart, etc.)
                    .offset(x = (-16).dp, y = -20.dp) // Adjust position with dp
                ) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_floting_button),
                    contentDescription = "Search"
                )
            }
        }
    ) {
        Navigation(navController = controller,viewModel = viewModel,pd = it)

    }
}

@Composable
fun DrawerItem(
    selected: Boolean,
    item: Screen.DrawerScreen,
    onDrawerItemClicked: () -> Unit,
){
//     val background = if (selected) Color.Green else Color.Transparent
    Row (modifier = Modifier.fillMaxWidth().
    padding(horizontal = 8.dp, vertical = 16.dp).
    clickable{
         onDrawerItemClicked()
    }){
        Icon(
            painter = painterResource(id = item.icon),
            contentDescription = item.dTitle,
            modifier = Modifier.padding(end = 8.dp, top = 4.dp)
        )
        Text(text = item.dTitle, style = MaterialTheme.typography.h4)
    }
}


@Preview(showBackground = true)
@Composable
fun mainScreenPreview(){
    MainScreen()
}

