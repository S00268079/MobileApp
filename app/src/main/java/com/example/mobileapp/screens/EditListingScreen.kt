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

@Composable
fun EditListingScreen(listing: Listing?,
                      listingViewModel: ListingViewModel,
                      onSaveComplete: () -> Unit) {
    if (listing == null) {
        Text("Listing not found")
        return
    }

    var title by rememberSaveable(listing.id) {
        mutableStateOf(listing.title)
    }

    var description by rememberSaveable(listing.id) {
        mutableStateOf(listing.description)
    }

    var price by rememberSaveable(listing.id) {
        mutableStateOf(listing.price.toString())
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {
        Text(
            text = "Edit Listing",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Item Title") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Description") },
            modifier = Modifier.fillMaxWidth(),
            minLines = 3,
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Price (€)") },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))
    }
    val priceValue = price.trim().toDoubleOrNull()
    val valid = title.isNotBlank() &&
            description.isNotBlank() &&
            priceValue != null &&
            priceValue.isFinite() &&
            priceValue >= 0.0

    Button(
        onClick = {
            if (valid && priceValue != null) {
                val updatedListing = listing.copy(
                    title = title.trim(),
                    description = description.trim(),
                    price = priceValue
                )

                listingViewModel.updateListing(updatedListing)
                onSaveComplete()
            }
        },
        enabled = valid,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text("Save Changes")
    }


    }