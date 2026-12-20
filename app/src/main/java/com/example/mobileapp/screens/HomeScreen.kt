package com.example.mobileapp.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.mobileapp.viewmodel.ListingViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.background
import androidx.compose.material3.Button
import androidx.compose.material3.Text


//Home Screen displays all available marketplace listings
@Composable
fun HomeScreen(onAddListingClick : () -> Unit,
               listingViewModel: ListingViewModel,
               onListingClick: (Int) -> Unit)
{
    //stores the text entered into the search bar
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }
    //Get listings from room database
    val listings by listingViewModel.listings.collectAsState(
        initial = emptyList()
    )
    //filters listings based on the user's search
    //ignores uppercase and lowercase differences
    val filteredListings = listings.filter { listing ->
        listing.title.contains(searchQuery.trim(),
            ignoreCase = true)
    }
    //main layout for the home screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        //displays the app name using the current theme
        Text(
            text = "Campus Swap",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))
        //search bar allows users to search listings by title
        OutlinedTextField(
            value = searchQuery,
            onValueChange = {searchQuery = it},
            label = { Text("Search Listings") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        //Display number of listings in the database
        Text("Listings in database: ${listings.size}")

        Spacer(modifier = Modifier.height(24.dp))
        //heading for the available listings section
        Text(
            text = "Available Listings",
            style = MaterialTheme.typography.titleLarge
        )
        //displays a message when no listings exist
        if (listings.isEmpty()){
            Text("No listings available yet.")
            //displays a message when no listings match the search
    } else if (filteredListings.isEmpty()) {
            Text("No matching listings found")
    }else {
        //displays matching listings in a scrollable list
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                //creates a card for each matching listing
                items(filteredListings) { listing ->
                    Card(
                        //opens the selected listing's details screen
                        onClick = {
                            onListingClick(listing.id)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        //displays the listing information inside the card
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = listing.title,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Text(
                                text = "€${listing.price}",
                                color = MaterialTheme.colorScheme.primary
                            )

                            Text(
                                text = listing.description,
                                style = MaterialTheme.typography.bodyMedium
                            )

                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        //allows user to save or unsave a listing
                        Button(
                            onClick = {
                                //changes the saved status of the listing
                                listingViewModel.updateListing(
                                    listing.copy(isSaved = !listing.isSaved)
                                )
                            }
                        ) {
                            //changes the button texted based on saved status
                            Text(
                                if (listing.isSaved) "Remove from Saved"
                                else "Save Listing"
                            )
                        }
                    }
                }
            }
        }




    }



}