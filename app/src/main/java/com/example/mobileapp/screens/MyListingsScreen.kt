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

//Screen that displays the listings and allows users to edit or delete them
@Composable
fun MyListingsScreen(listingViewModel: ListingViewModel,
                     onEditClick: (Int) -> Unit) {

    //retrieves all listings from the database through the viewmodel
    val listings by listingViewModel.listings.collectAsState(
        initial = emptyList()

    )
    //stores the listing selected for deletion
    //null means no listing currently selected
    var listingToDelete by remember {
        mutableStateOf<Listing?>(null)
    }
    //main layout for My listings screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        //Displays the screen heading using the app theme
        Text(
            text = "My Listings",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(16.dp))

        //Displays a message is there are no listings
        if (listings.isEmpty()) {
            Text("You haven't added any listings yet.")
        } else {
            //displays all listings in a scrollable list
            LazyColumn {
                //creates a card for each listings
                //uses the listing ID as a unique key
                items(listings, key = { it.id }) { listing ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        //arranges listing information and buttons vertically
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            //displays the listing title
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
                            //button opens the edit listing screen
                            Button(
                                onClick = {
                                    //passes the selected listing ID for editing
                                    onEditClick(listing.id)
                                }
                            ) {
                                Text("Edit")
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            //button opens the delete confirmation dialog
                            OutlinedButton(
                                onClick = {
                                    //stores the listing selected for deletion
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
    //displays the confirmation dialog when a listing is selected
    listingToDelete?.let { selectedListing ->
        AlertDialog(
            //closes the dialog without deleting the listing
            onDismissRequest = {
                listingToDelete = null
            },
            //displays the dialog heading
            title = {
                Text("Delete Listing?")
            },
            //asks the user to confirm deletion
            text = {
                Text(
                    "Are you sure you want to delete '${selectedListing.title}'?"
                )
            },
            //button confirms and deletes the selected listing
            confirmButton = {
                TextButton(
                    onClick = {
                        //sends the listing to the viewmodel for deletion
                        listingViewModel.deleteListing(selectedListing)
                        listingToDelete = null //closes the confirmation dialog
                    }
                ) {
                    Text(
                        "Delete",
                        color = MaterialTheme.colorScheme.error
                    )
                }
            },
            //button cancels the deletion
            dismissButton = {
                TextButton(
                    onClick = {
                        //closes the dialog without making changes
                        listingToDelete = null
                    }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}

