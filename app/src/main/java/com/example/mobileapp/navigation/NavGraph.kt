package com.example.mobileapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.mobileapp.screens.AddListingScreen
import com.example.mobileapp.screens.CameraScreen
import com.example.mobileapp.screens.EditListingScreen
import com.example.mobileapp.screens.HomeScreen
import com.example.mobileapp.screens.ItemDetailsScreen
import com.example.mobileapp.screens.MyListingsScreen
import com.example.mobileapp.screens.SavedListingsScreen
import com.example.mobileapp.screens.SettingsScreen
import com.example.mobileapp.viewmodel.ListingViewModel


sealed class Screen(val route: String) {
    object Home : Screen("home")
    object AddListing : Screen("add_listing")
    object Camera : Screen("camera")
    object ItemDetails : Screen("item_details")
    object MyListings : Screen("my_listings")
    object EditListings : Screen("edit_listing")
    object SavedListings :Screen("saved_listings")
    object Settings : Screen("settings")
}

@Composable
fun AppNavGraph(listingViewModel: ListingViewModel){
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    )
    {
        composable(Screen.Home.route) {
            HomeScreen(
                onAddListingClick = {
                    navController.navigate(Screen.AddListing.route)
                },
                listingViewModel = listingViewModel
            )
        }
        composable(Screen.AddListing.route) {
            AddListingScreen()
        }
        composable(Screen.Camera.route){
            CameraScreen()
        }
        composable(Screen.ItemDetails.route){
            ItemDetailsScreen()
        }
        composable(Screen.MyListings.route){
            MyListingsScreen()
        }
        composable(Screen.EditListings.route){
            EditListingScreen()
        }
        composable(Screen.SavedListings.route){
            SavedListingsScreen()
        }
        composable(Screen.Settings.route){
            SettingsScreen()
        }
    }
}