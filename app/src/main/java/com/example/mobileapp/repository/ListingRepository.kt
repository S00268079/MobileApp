package com.example.mobileapp.repository

import com.example.mobileapp.data.Listing
import com.example.mobileapp.data.ListingDao

class ListingRepository(private val dao: ListingDao) {
    fun getAllListings() = dao.getAllListings()
    suspend fun insert(listing: Listing) = dao.insert(listing)
    suspend fun update(listing: Listing) =dao.update(listing)
    suspend fun delete(listing: Listing) = dao.delete(listing)
}