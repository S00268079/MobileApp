package com.example.mobileapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey


@Entity
data class Listing(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val price: Double,
    val imageUri: String,
    val isSaved: Boolean = false
)
