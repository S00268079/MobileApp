package com.example.mobileapp.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.mobileapp.data.Listing
import com.example.mobileapp.viewmodel.ListingViewModel

//Screen that allows users to edit an existing listing
@Composable
fun EditListingScreen(listing: Listing?,
                      listingViewModel: ListingViewModel,
                      onSaveComplete: () -> Unit) {
    //displays a message if the selected listing cannot be found
    if (listing == null) {
        Text("Listing not found")
        return
    }
    //stores the current listing title and allows it to be edited
    var title by rememberSaveable(listing.id) {
        mutableStateOf(listing.title)
    }
    //stores the current description
    var description by rememberSaveable(listing.id) {
        mutableStateOf(listing.description)
    }
    //stores the current price as text so it can be edited
    var price by rememberSaveable(listing.id) {
        mutableStateOf(listing.price.toString())
    }
//main layout for the edit listing screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        //displays the screen heading using the app theme
        Text(
            text = "Edit Listing",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(20.dp))
    //Text field for updating the listing title
        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Item Title") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))
//Text field for updating the listing description
        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))
//Text field for updating the listing price
        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price (€)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
    //converts the entered price into a double
    val priceValue = price.trim().toDoubleOrNull()
    //checks that all fields contain valid information
    val valid = title.isNotBlank() &&
            description.isNotBlank() &&
            priceValue != null &&
            priceValue.isFinite() &&
            priceValue >= 0.0
//button that saved the updating listing information
    Button(
        onClick = {
            //only saves changes when the entered information is valid
            if (valid && priceValue != null) {
                //creates an updated copy of the existing listing
                val updatedListing = listing.copy(
                    title = title.trim(),
                    description = description.trim(),
                    price = priceValue
                )
                //sends the updating listing to the viewmodel
                listingViewModel.updateListing(updatedListing)
                //returns to the previous screen after requesting the update
                onSaveComplete()
            }
        },
        //disables the button when the entered information is invalid
        enabled = valid,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Save Changes")
    }


    }