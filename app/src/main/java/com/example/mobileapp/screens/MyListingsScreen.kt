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
import androidx.compose.material3.Button
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TextButton
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.mobileapp.data.Listing

@Composable
fun MyListingsScreen(listingViewModel: ListingViewModel,
                     onEditClick: (Int) -> Unit) {

    val listings by listingViewModel.listings.collectAsState(
        initial = emptyList()

    )
    var listingToDelete by remember {
        mutableStateOf<Listing?>(null)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Text(
            text = "My Listings",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (listings.isEmpty()) {
            Text("You haven't added any listings yet.")
        } else {
            LazyColumn {
                items(listings, key = { it.id }) { listing ->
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
                                    onEditClick(listing.id)
                                }
                            ) {
                                Text("Edit")
                            }
                            Spacer(modifier = Modifier.height(8.dp))

                            OutlinedButton(
                                onClick = {
                                    listingToDelete = listing
                                }
                            ) {
                                Text(
                                    text = "Delete",
                                    color = MaterialTheme.colorScheme.error
                                )
                            }
                        }
                    }
                }
            }
        }
    }
    listingToDelete?.let { selectedListing ->
        AlertDialog(
            onDismissRequest = {
                listingToDelete = null
            },
            title = {
                Text("Delete Listing?")
            },
            text = {
                Text(
                    "Are you sure you want to delete '${selectedListing.title}'?"
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        listingViewModel.deleteListing(selectedListing)
                        listingToDelete = null
                    }
                ) {
                    Text(
                        "Delete",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        listingToDelete = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

