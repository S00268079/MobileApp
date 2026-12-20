package com.example.mobileapp.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobileapp.viewmodel.ListingViewModel

//Screen that displays all listings saved by the user
@Composable
fun SavedListingsScreen(listingViewModel: ListingViewModel) {
//retrieves all listings from the database through the viewmodel
    val listings by listingViewModel.listings.collectAsState(
        initial = emptyList()
    )
    //filters the listing to only show items marked as saved
    val savedListings = listings.filter { it.isSaved }
//main layout for the saved listings screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        //displays the screen heading using the app theme
        Text(
            text = "Saved Listings",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))
//displays a message if the user has not saved any listings
        if (savedListings.isEmpty()) {
            Text("You haven't saved any listings yet.")
        } else {
            //displays saved listings in a scrollable list
            LazyColumn {
                items(savedListings, key = { it.id }) { listing ->
                    //created a card for each saved listing
                    //uses the listing ID as a unique key
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        //arranges the listing information vertically
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            //displays the title of the saved list
                            Text(
                                text = listing.title,
                                style = MaterialTheme.typography.titleMedium
                            )
                            //displays the listing price in euros

                            Text(
                                text = "€${listing.price}",
                                color = MaterialTheme.colorScheme.primary
                            )
                            //displays the listing description
                            Text(
                                text = listing.description,
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Spacer(modifier = Modifier.height(12.dp))
                            //button removes the listing from saved items
                            Button(
                                onClick = {
                                    //updates the listing's saved status to false
                                    listingViewModel.updateListing(
                                        listing.copy(isSaved = false)
                                    )
                                }
                            ) {
                                Text("Remove from Saved")
                            }
                        }
                    }
                }
            }
        }
    }
}