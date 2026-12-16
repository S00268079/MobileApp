package com.example.mobileapp.data


import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ListingDao {
    @Insert
    suspend fun insert(listing: Listing)
    @Update
    suspend fun update(listing: Listing)
    @Delete
    suspend fun delete(listing: Listing)
    @Query("SELECT * FROM Listing")
    fun getAllListings(): Flow<List<Listing>>
}