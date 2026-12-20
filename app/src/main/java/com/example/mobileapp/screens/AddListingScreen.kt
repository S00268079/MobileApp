package com.example.mobileapp.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material3.Button
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.mobileapp.viewmodel.CameraPreviewViewModel
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.background
import com.example.mobileapp.viewmodel.ListingViewModel
import com.example.mobileapp.data.Listing


//Screen that allows users to create a new listing
@Composable
fun AddListingScreen(listingViewModel: ListingViewModel) {
//stores the title entered
    var title by rememberSaveable {
        mutableStateOf("")
    }
    //stores the description
    var description by rememberSaveable {
        mutableStateOf("")
    }
    //stores the price
    var price by rememberSaveable {
        mutableStateOf("")
    }
    //controls whether the camera preview is displayed
    var showCamera by rememberSaveable {
        mutableStateOf(false)
    }
    //stores error messages when saving fails
    var saveError by rememberSaveable {
        mutableStateOf("")
    }
    //stores the URI of the photo taken by the user
    var imageUri by rememberSaveable {
        mutableStateOf("")
    }
    //Gets the current android context for checking permissions
    val context = LocalContext.current
    //requests camera permission from the user
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) {
        isGranted ->
        if (isGranted){
            //Camera permission granted
            showCamera = true
        } else{
            //Camera permission denied
            showCamera = false
        }
    }
    //main layout for the add listing screen
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ){
        //displays the screen heading using the app theme
        Text("Add New Listing",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary)

        Spacer(modifier = Modifier.height(24.dp))
        //Text field for entering the item title
        OutlinedTextField(
            value = title,
            onValueChange = {title = it},
            label = {Text("Item Title")},
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))
        //Text field for entering the item description
        OutlinedTextField(
            value = description,
            onValueChange = {description = it},
            label = {Text("Description")},
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(12.dp))
        //Text field for entering the item price in euros
        OutlinedTextField(
            value = price,
            onValueChange = {price = it},
            label = {Text("Price (€)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))
    //Button that checks camera permission before opening the camera
        Button(
            onClick = {
                //checks whether camera permission has already been granted
                if (ContextCompat.checkSelfPermission(
                        context,
                        Manifest.permission.CAMERA
                    ) == PackageManager.PERMISSION_GRANTED
                ) {
                    // Camera permission already granted
                    showCamera = true
                } else {
                    cameraPermissionLauncher.launch(
                        Manifest.permission.CAMERA
                    )
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)

        ){
            Text("Add Photo")
        }
        Spacer(modifier = Modifier.height(16.dp))
        //displays the camera preview when showCamera is true
        if (showCamera){
            //creates the viewmodel used by the camera preview
            val cameraViewModel: CameraPreviewViewModel = viewModel()

            CameraPreviewScreen(
                viewModel = cameraViewModel,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),
                //saves the photo URI photo is captured
                onPhotoSaved = { uri ->
                    imageUri = uri
                    showCamera = false //Hides the camera after saving the photo
                    saveError = ""
                },
                //Displays an error message if the camera fails
                onError = { message ->
                    saveError = message
                }
            )
        }
        Spacer(modifier = Modifier.height(20.dp))
        //Button that validates and saves the new listing
        Button(
            onClick = {
                // converts the entered price into a double
                val priceValue = price.trim().toDoubleOrNull()
                //Checks that the title and description are not empty
                if (title.isBlank() || description.isBlank()) {
                    saveError = "Please enter a title and description."
                    //checks that the price is valid non-negative number
                } else if (priceValue == null ||
                    !priceValue.isFinite() ||
                    priceValue < 0.0) {
                    saveError = "Please enter a valid price."
                } else {
                    saveError = "" //clears previous error messages
                    //creates a new listing object using the entered details
                    val newListing = Listing(
                        title = title.trim(),
                        description = description.trim(),
                        price = priceValue,
                        imageUri = imageUri
                    )
                    //sends the new listing to the viewmodel to be saved
                    listingViewModel.addListing(newListing)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Save Listing")
        }
        //Displays an error message if validation or the camera fails
        if (saveError.isNotEmpty()) {
            Text(
                text = saveError,
                color = MaterialTheme.colorScheme.error
            )
        }
    }

}