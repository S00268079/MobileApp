package com.example.mobileapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.camera.core.Preview
import androidx.camera.core.SurfaceRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import android.content.Context
import androidx.lifecycle.LifecycleOwner
import androidx.camera.core.CameraSelector
import androidx.camera.core.SessionConfig
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.lifecycle.awaitInstance
import kotlinx.coroutines.awaitCancellation
import androidx.camera.core.ImageCapture
import androidx.camera.core.ImageCaptureException
import androidx.core.content.ContextCompat
import android.net.Uri
import java.io.File

//viewmodel that manages the camera preview and photo capture
class CameraPreviewViewModel : ViewModel(){
    //stores the current camera surface request
    private val _surfaceRequests =
        MutableStateFlow<SurfaceRequest?>(null)
//allows the camera preview screen to observe surface request
    val surfaceRequests: StateFlow<SurfaceRequest?> =
        _surfaceRequests.asStateFlow()
//creates the camera preview
    private val preview = Preview.Builder()
        .build().apply {
            //sends new surface requests to the stateFlow
            setSurfaceProvider { request ->
                _surfaceRequests.value = request
            }

        }
    //creates the ImageCapture object used to take photos
    private val imageCapture = ImageCapture.Builder().build()
    //connects camera to the current screen lifecycle
    suspend fun bindToCamera(
        appContext: Context,
        lifecycleOwner: LifecycleOwner
    ) {
        //gets the camera provider for accessing the device camera
        val cameraProvider =
            ProcessCameraProvider.awaitInstance(appContext)

        //combines the camera preview and photo capture functionality
        val sessionConfig = SessionConfig(preview, imageCapture)

        try {
            //connects the back camera to the current lifecycle
            cameraProvider.bindToLifecycle(
                lifecycleOwner,
                CameraSelector.DEFAULT_BACK_CAMERA,
                sessionConfig
            )

            //keeps the camera session active until cancelled
            awaitCancellation()
        } finally {
            //releases the camera session when it is no longer
            cameraProvider.unbind(sessionConfig)
        }
    }

    //takes a photo and saves it to the app's internal storage
    fun takePhoto(
        context: Context,
        onPhotoSaved: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        //creates a folder for storing listing photo
        val photoDirectory = File(context.filesDir, "listing_photos")
        photoDirectory.mkdirs()

        //creates unique filename using the current time
        val photoFile = File(
            photoDirectory,
            "listing_${System.currentTimeMillis()}.jpg"
        )
        //sets the file location where the photo will be saved
        val outputOptions =
            ImageCapture.OutputFileOptions.Builder(photoFile).build()

        //captures the photo using CameraX
        imageCapture.takePicture(
            outputOptions,
            //Runs the callback on the main thread
            ContextCompat.getMainExecutor(context),
            object : ImageCapture.OnImageSavedCallback {

                //called when the photo has been saved successfully
                override fun onImageSaved(
                    outputFileResults: ImageCapture.OutputFileResults
                ) {
                    //converts the saved file location into a URI
                    //send the URI back to the add listing screen
                    onPhotoSaved(Uri.fromFile(photoFile).toString())
                }

                //called if an error occurs while saving the photo
                override fun onError(
                    exception: ImageCaptureException
                ) {
                    //sends the error message back to the screen
                    onError(exception.message ?: "Could not save photo")
                }
            }
        )
    }
}
