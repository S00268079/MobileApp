package com.example.mobileapp.repository

import com.example.mobileapp.data.Listing
import com.example.mobileapp.data.ListingDao

//Repository manages communication between the viewmodel and database
class ListingRepository(private val dao: ListingDao) {
    //retrieves all listings from the database
    fun getAllListings() = dao.getAllListings()
    //adds a new listing to the database
    suspend fun insert(listing: Listing) = dao.insert(listing)
    //updates an existing listing in the database
    suspend fun update(listing: Listing) =dao.update(listing)
    //deletes a listing from the database
    suspend fun delete(listing: Listing) = dao.delete(listing)
}