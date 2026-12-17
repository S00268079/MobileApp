package com.example.mobileapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mobileapp.data.Listing
import com.example.mobileapp.repository.ListingRepository
import kotlinx.coroutines.launch

class ListingViewModel(private val repository: ListingRepository) : ViewModel() {
    val listings = repository.getAllListings()

    fun addListing(listing: Listing) {
        viewModelScope.launch {
            repository.insert(listing)
        }
    }

    fun updateListing(listing: Listing) {
        viewModelScope.launch {
            repository.update(listing)
        }
    }

    fun deleteListing(listing: Listing) {
        viewModelScope.launch {
            repository.delete(listing)
        }
    }
}
