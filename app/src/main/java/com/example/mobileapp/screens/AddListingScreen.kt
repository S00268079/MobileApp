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



@Composable
fun AddListingScreen(listingViewModel: ListingViewModel) {

    var title by rememberSaveable {
        mutableStateOf("")
    }
    var description by rememberSaveable {
        mutableStateOf("")
    }
    var price by rememberSaveable {
        mutableStateOf("")
    }
    var showCamera by rememberSaveable {
        mutableStateOf(false)
    }
    var saveError by rememberSaveable {
        mutableStateOf("")
    }
    var imageUri by rememberSaveable {
        mutableStateOf("")
    }

    val context = LocalContext.current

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
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ){
        Text("Add New Listing",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary)

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = title,
            onValueChange = {title = it},
            label = {Text("Item Title")},
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            shape = RoundedCornerShape(16.dp)
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = description,
            onValueChange = {description = it},
            label = {Text("Description")},
            modifier = Modifier.fillMaxWidth(),
            minLines = 3
        )

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = price,
            onValueChange = {price = it},
            label = {Text("Price (€)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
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
        //Shows camera status
        if (showCamera){
            val cameraViewModel: CameraPreviewViewModel = viewModel()

            CameraPreviewScreen(
                viewModel = cameraViewModel,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(250.dp),

                onPhotoSaved = { uri ->
                    imageUri = uri
                    showCamera = false
                    saveError = ""
                },

                onError = { message ->
                    saveError = message
                }
            )
        }
        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                // We will connect database saving here
                val priceValue = price.trim().toDoubleOrNull()

                if (title.isBlank() || description.isBlank()) {
                    saveError = "Please enter a title and description."
                } else if (priceValue == null ||
                    !priceValue.isFinite() ||
                    priceValue < 0.0) {
                    saveError = "Please enter a valid price."
                } else {
                    saveError = ""

                    val newListing = Listing(
                        title = title.trim(),
                        description = description.trim(),
                        price = priceValue,
                        imageUri = imageUri
                    )

                    listingViewModel.addListing(newListing)
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Save Listing")
        }

        if (saveError.isNotEmpty()) {
            Text(
                text = saveError,
                color = MaterialTheme.colorScheme.error
            )
        }
    }

}