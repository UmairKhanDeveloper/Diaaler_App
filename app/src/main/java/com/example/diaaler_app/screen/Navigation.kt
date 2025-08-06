package com.example.diaaler_app.screen

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@Composable
fun Navigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Screens.HomeScreen.route) {
        composable(Screens.HomeScreen.route) {
            HomeScreen(navController)
        }

        composable(Screens.ContactsEditScreen.route) {
            ContactsEditScreen(navController)
        }
        composable(Screens.CallActiveScreen.route) {
            CallActiveScreen(navController)
        }
        composable(Screens.CallEndedScreen.route) {
            CallEndedScreen(navController)
        }
        composable(Screens.CallLogScreen.route) {
            CallLogScreen(navController)
        }




    }
}


sealed class Screens(
    val route: String,
    val title: String,
    val Icon: ImageVector,

    ) {
    object HomeScreen : Screens(
        "HomeScreen",
        "HomeScreen",
        Icon = Icons.Filled.Add,
    )
    object ContactsEditScreen : Screens(
        "ContactsEditScreen",
        "ContactsEditScreen",
        Icon = Icons.Filled.Add,
    )
  object CallActiveScreen : Screens(
        "CallActiveScreen",
        "CallActiveScreen",
        Icon = Icons.Filled.Add,
    )
    object CallEndedScreen : Screens(
        "CallEndedScreen",
        "CallEndedScreen",
        Icon = Icons.Filled.Add,
    )
    object CallLogScreen : Screens(
        "CallLogScreen",
        "CallLogScreen",
        Icon = Icons.Filled.Add,
    )



}