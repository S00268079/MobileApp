package com.example.mobileapp.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.example.mobileapp.viewmodel.CameraPreviewViewModel
import androidx.camera.compose.CameraXViewfinder
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
//Displays the camera preview and allows users to take photos
@Composable
fun CameraPreviewScreen(viewModel: CameraPreviewViewModel,
                        modifier: Modifier = Modifier,
                        onPhotoSaved: (String) -> Unit,
                        onError: (String) -> Unit
) {
    //observes camera surface requests from the viewmodel
    val surfaceRequest by viewModel.surfaceRequests.collectAsState()
    //gets the current lifecycle owner and android context
    val lifecycleOwner = LocalLifecycleOwner.current
    val context = LocalContext.current
    //connects the camera to the current screen lifecycle
    LaunchedEffect(lifecycleOwner) {
        viewModel.bindToCamera(
            context.applicationContext,
            lifecycleOwner
        )
    }
    //main layout containing the camera preview and capture button
    Column(
        modifier = modifier
    ) {
        //displays the camera preview when a surface request is available
        surfaceRequest?.let { request ->
            CameraXViewfinder(
                surfaceRequest = request,
                modifier = Modifier
                    .fillMaxWidth()
                    //allows the camera preview to fill available space
                    .weight(1f)
                    //adds rounded corners to the camera preview
                    .clip(RoundedCornerShape(20.dp))
            )
        }
        //button used to capture a photo
        Button(
            onClick = {
                //calls the viewmodel to take and save a photo
                viewModel.takePhoto(
                    context = context,
                    onPhotoSaved = onPhotoSaved, //returns the saved photo URI
                    onError = onError //returns an error message of capturing fails
                )
            },
            //enables the button only when the camera preview is ready
            enabled = surfaceRequest != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Take Photo")
        }
    }
}