package com.example.mobileapp.data


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

//Defines the database operations for listings
@Dao
interface ListingDao {
    //add a new listing to the database
    @Insert
    suspend fun insert(listing: Listing)
    //updates a existing listing from the database
    @Update
    suspend fun update(listing: Listing)
    //deletes a listing from the database
    @Delete
    suspend fun delete(listing: Listing)
    //retrieves all listings stored in the database
    //flow automatically updates when listings change
    @Query("SELECT * FROM Listing")
    fun getAllListings(): Flow<List<Listing>>
}