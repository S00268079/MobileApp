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
    val bottomNavItems = listOf(
        Screen.Home to "Home",
        Screen.AddListing to "Add",
        Screen.MyListings to "My Listings",
        Screen.SavedListings to "Saved",
        Screen.Settings to "Settings"
    )

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            ) {
                bottomNavItems.forEach { (screen, label) ->
                    NavigationBarItem(
                        selected = currentRoute == screen.route,

                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(
                                    navController.graph.findStartDestination().id
                                ) {
                                    saveState = true
                                }

                                launchSingleTop = true
                                restoreState = true
                            }
                        },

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

                        label = {
                            Text(label)
                        }
                    )
                }
            }
        }
    ) { innerPadding ->


        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.padding(innerPadding)
        )
        {
            composable(Screen.Home.route) {
                HomeScreen(
                    onAddListingClick = {
                        navController.navigate(Screen.AddListing.route)
                    },
                    listingViewModel = listingViewModel,
                    onListingClick = { listingId ->
                        navController.navigate(
                            "${Screen.ItemDetails.route}/$listingId"
                        )
                    }
                )
            }
            composable(Screen.AddListing.route) {
                AddListingScreen(listingViewModel = listingViewModel)
            }
            composable(Screen.Camera.route) {
                CameraScreen()
            }
            composable(
                route = "${Screen.ItemDetails.route}/{listingId}",
                arguments = listOf(
                    navArgument("listingId") {
                        type = NavType.IntType
                    }
                )
            ) { navBackStackEntry ->
                val listingId =
                    navBackStackEntry.arguments?.getInt("listingId")

                val listings by listingViewModel.listings.collectAsState(
                    initial = emptyList()
                )
                val selectedListing = listings.find {
                    it.id == listingId
                }
                ItemDetailsScreen(listing = selectedListing)
            }
            composable(Screen.MyListings.route) {
                MyListingsScreen(
                    listingViewModel = listingViewModel,
                    onEditClick = { listingId ->
                        navController.navigate(
                            "${Screen.EditListings.route}/$listingId"
                        )
                    })
            }
            composable(
                route = "${Screen.EditListings.route}/{listingId}",
                arguments = listOf(navArgument("listingId") {
                    type = NavType.IntType
                }
                )
            ) { backStackEntry ->

                val listingId = backStackEntry.arguments?.getInt("listingId")

                val listings by listingViewModel.listings.collectAsState(
                    initial = emptyList()
                )

                val selectedListing = listings.find {
                    it.id == listingId
                }
                EditListingScreen(
                    listing = selectedListing,
                    listingViewModel = listingViewModel,
                    onSaveComplete = {
                        navController.popBackStack()
                    }
                )
            }
            composable(Screen.SavedListings.route) {
                SavedListingsScreen(listingViewModel = listingViewModel)
            }
            composable(Screen.Settings.route) {
                SettingsScreen()
            }


        }
    }
}