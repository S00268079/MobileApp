package com.example.mobileapp.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [Listing::class],
    version = 2
)
//main database class that extends RoomDatabase
abstract class AppDatabase : RoomDatabase() {

    //provides access to the listingDao
    //Allows the app to add, update, delete and retrieve listings
    abstract fun listingDao(): ListingDao
}