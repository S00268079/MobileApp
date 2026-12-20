package com.example.mobileapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class Listing(
    @PrimaryKey(autoGenerate = true) //unique ID for each listing, automatically generated
    val id: Int = 0,
    val title: String,
    val description: String,
    val price: Double,
    val imageUri: String,
    //tracks whether the user has saved the listing
    val isSaved: Boolean = false
)
