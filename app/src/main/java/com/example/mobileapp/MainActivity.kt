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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        //Create the room database
        val database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "marketplace_database"

        ).addMigrations(MIGRATION_1_2)
            .build()

        //Connect the repository to the database
        val repository = ListingRepository(
            database.listingDao()
        )
        val listingViewModel = ViewModelProvider(
            this,
            ListingViewModelFactory(repository)
        )[ListingViewModel::class.java]

        setContent {
            MobileAppTheme() {
                AppNavGraph(listingViewModel = listingViewModel)



            }
        }
    }
}

