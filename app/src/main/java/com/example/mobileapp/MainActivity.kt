package com.example.mobileapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mobileapp.navigation.AppNavGraph
import com.example.mobileapp.ui.theme.MobileAppTheme
import androidx.room.Room
import com.example.mobileapp.data.AppDatabase
import com.example.mobileapp.repository.ListingRepository
import androidx.lifecycle.ViewModelProvider
import com.example.mobileapp.viewmodel.ListingViewModel
import com.example.mobileapp.viewmodel.ListingViewModelFactory
import com.example.mobileapp.data.MIGRATION_1_2

//Main activity that starts the Campus Swap app
class MainActivity : ComponentActivity() {
    //called when the app activity is created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //allows the app to display content edge to edge
        enableEdgeToEdge()

        //Create the room database for storing marketplace listings
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "marketplace_database"
        //adds the migrations from database version 1 to version 2
        ).addMigrations(MIGRATION_1_2)
            .build()

        //Creates the repository and connects it to the listingDao
        val repository = ListingRepository(
            database.listingDao()
        )
        //creates the ListingViewModel using the ViewModel factory
        //Passes the repository to the ViewModel
        val listingViewModel = ViewModelProvider(
            this,
            ListingViewModelFactory(repository)
        )[ListingViewModel::class.java]


        setContent {
            //applies the custom app theme and colors
            MobileAppTheme() {
                //allows screens to access and manage listing data
                AppNavGraph(listingViewModel = listingViewModel)



            }
        }
    }
}

