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

@Composable
fun SavedListingsScreen(listingViewModel: ListingViewModel) {

    val listings by listingViewModel.listings.collectAsState(
        initial = emptyList()
    )

    val savedListings = listings.filter { it.isSaved }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "Saved Listings",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (savedListings.isEmpty()) {
            Text("You haven't saved any listings yet.")
        } else {
            LazyColumn {
                items(savedListings, key = { it.id }) { listing ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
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

                            Spacer(modifier = Modifier.height(12.dp))

                            Button(
                                onClick = {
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