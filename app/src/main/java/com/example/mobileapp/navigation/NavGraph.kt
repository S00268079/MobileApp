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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.getValue
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.padding
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Settings
import androidx.navigation.navArgument
import androidx.navigation.NavType
import androidx.compose.runtime.collectAsState

//Defines the routes used to navigate between screens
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
//Main navigation function for Campus Swap app
@Composable
fun AppNavGraph(listingViewModel: ListingViewModel){
    val navController = rememberNavController() //creates navigation controller to manage screen changes
    val bottomNavItems = listOf(
        Screen.Home to "Home",
        Screen.AddListing to "Add",
        Screen.MyListings to "My Listings",
        Screen.SavedListings to "Saved",
        Screen.Settings to "Settings"
    )
//tracks the current screen to highlight the selected navigation item
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    //Scaffold provides the main layout and bottom navigation
    Scaffold(
        bottomBar = {
            //creates the bottom navigation bar using the app theme
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ) {
                //creates items for each main screen
                bottomNavItems.forEach { (screen, label) ->
                    NavigationBarItem(
                        selected = currentRoute == screen.route,
                        //navigates to the selected when clicked
                        onClick = {
                            navController.navigate(screen.route) {
                                //returns to the starting destination
                                //while saving navigation state
                                popUpTo(
                                    navController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }
                                //prevents multiple copies
                                launchSingleTop = true
                                restoreState = true //restores the previous screen state
                            }
                        },
                        //Displays the correct icon for each navigation item
                        icon = {
                            val icon = when (screen) {
                                Screen.Home -> Icons.Default.Home
                                Screen.AddListing -> Icons.Default.Add
                                Screen.MyListings -> Icons.Default.List
                                Screen.SavedListings -> Icons.Default.Favorite
                                Screen.Settings -> Icons.Default.Settings
                                else -> Icons.Default.Home
                            }
                            Icon(
                                imageVector = icon,
                                contentDescription = label
                            )
                        },
                        //displays the name below each navigation icon
                        label = {
                            Text(label)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->

        //NavHosts controls which screen is displayed
        //Home is the first screen shown when the app opens
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        )
        {
            //Home screen displays available marketplace listings
            composable(Screen.Home.route) {
                HomeScreen(
                    //opens the add listings screen
                    onAddListingClick = {
                        navController.navigate(Screen.AddListing.route)
                    },
                    listingViewModel = listingViewModel,
                    //opens the item details screen from the selected listing
                    onListingClick = { listingId ->
                        navController.navigate(
                            "${Screen.ItemDetails.route}/$listingId"
                        )
                    }
                )
            }
            //add listing screen allows user to create new listings
            composable(Screen.AddListing.route) {
                AddListingScreen(listingViewModel = listingViewModel)
            }
            //camera screen for camera functionality
            composable(Screen.Camera.route) {
                CameraScreen()
            }
            //Item details screen displays information about selected item
            composable(
                route = "${Screen.ItemDetails.route}/{listingId}",
                arguments = listOf(
                    navArgument("listingId") {
                        type = NavType.IntType
                    }
                )
            ) { navBackStackEntry ->
                //get ID of the selected listing
                val listingId =
                    navBackStackEntry.arguments?.getInt("listingId")
                //collects the listing from the viewmodel
                val listings by listingViewModel.listings.collectAsState(
                    initial = emptyList()
                )
                //finds the listing that matches the selected ID
                val selectedListing = listings.find {
                    it.id == listingId
                }
                //Displays the selected listings details
                ItemDetailsScreen(listing = selectedListing)
            }
            //My listings screen displays listings created by the user
            composable(Screen.MyListings.route) {
                MyListingsScreen(
                    listingViewModel = listingViewModel,
                    //opens
                    onEditClick = { listingId ->
                        navController.navigate(
                            "${Screen.EditListings.route}/$listingId"
                        )
                    })
            }
            //Edit listings screen allows exiting listings to be updated
            composable(
                route = "${Screen.EditListings.route}/{listingId}",
                arguments = listOf(navArgument("listingId") {
                    type = NavType.IntType
                }
                )
            ) { backStackEntry ->
                //Gets ID of the listing being edited
                val listingId = backStackEntry.arguments?.getInt("listingId")
                //collects the latest listings from the viewmodel
                val listings by listingViewModel.listings.collectAsState(
                    initial = emptyList()
                )
                //displays the edit listing screen
                val selectedListing = listings.find {
                    it.id == listingId
                }
                //returns to the previous screen after saving
                EditListingScreen(
                    listing = selectedListing,
                    listingViewModel = listingViewModel,
                    onSaveComplete = {
                        navController.popBackStack()
                    }
                )
            }
            //saved listings screen displays listings marked as saved
            composable(Screen.SavedListings.route) {
                SavedListingsScreen(listingViewModel = listingViewModel)
            }
            //settings screen displays the app settings
            composable(Screen.Settings.route) {
                SettingsScreen()
            }


        }
    }
}