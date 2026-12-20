package com.example.mobileapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileapp.data.Listing
import com.example.mobileapp.repository.ListingRepository
import kotlinx.coroutines.launch

//Viewmodel manages listing data between the UI and repository
class ListingViewModel(private val repository: ListingRepository) : ViewModel() {
    //retrieves all listing from the repository
    //allows the UI to receive updated listing data
    val listings = repository.getAllListings()

    //adds a new listing to the database
    fun addListing(listing: Listing) {
        viewModelScope.launch { //launches a coroutine to perform the database operation
            repository.insert(listing) //sends the new listing to the repository
        }
    }
//updates an existing listing in the database
    fun updateListing(listing: Listing) {
        viewModelScope.launch { //launches a coroutine to the update listing
            repository.update(listing) //sends the updated listing to the repository
        }
    }

    //deletes an existing listing from the database
    fun deleteListing(listing: Listing) {
        viewModelScope.launch { //launches a coroutine to delete the listing
            repository.delete(listing) //sends the selected listing to the repository
        }
    }
}
