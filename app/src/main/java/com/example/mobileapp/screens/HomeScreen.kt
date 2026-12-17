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
import androidx.compose.material3.Button
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import com.example.mobileapp.viewmodel.ListingViewModel
import androidx.compose.runtime.collectAsState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.layout.layout

@Composable
fun HomeScreen(onAddListingClick : () -> Unit,
               listingViewModel: ListingViewModel)
{
    var searchQuery by rememberSaveable {
        mutableStateOf("")
    }
    //Get listings from room database
    val listings by listingViewModel.listings.collectAsState(
        initial = emptyList()
    )
    val filteredListings = listings.filter { listing ->
        listing.title.contains(searchQuery.trim(),
            ignoreCase = true)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Campus Marketplace",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = searchQuery,
            onValueChange = {searchQuery = it},
            label = { Text("Search Listings") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        Button(
            onClick = onAddListingClick
        ) {
            Text("Add New Listing")
        }

        //Display number of listings in the database
        Text("Listings in database: ${listings.size}")

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Available Listings",
            style = MaterialTheme.typography.titleLarge
        )
        if (listings.isEmpty()){
            Text("No listings available yet.")
    } else if (filteredListings.isEmpty()) {
            Text("No matching listings found")
    }else {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            items(filteredListings) { listing ->
                Card(
                    modifier = Modifier.fillMaxWidth()
                        .padding(vertical = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(listing.title)

                        Text("€${listing.price}")

                        Text(listing.description)
                    }
                }
            }
        }
        }




    }



}