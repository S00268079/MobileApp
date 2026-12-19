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


class CameraPreviewViewModel : ViewModel(){
    private val _surfaceRequests =
        MutableStateFlow<SurfaceRequest?>(null)

    val surfaceRequests: StateFlow<SurfaceRequest?> =
        _surfaceRequests.asStateFlow()

    private val preview = Preview.Builder()
        .build().apply {
            setSurfaceProvider { request ->
                _surfaceRequests.value = request
            }

        }
    private val imageCapture = ImageCapture.Builder().build()
    suspend fun bindToCamera(
        appContext: Context,
        lifecycleOwner: LifecycleOwner
    ) {
        val cameraProvider =
            ProcessCameraProvider.awaitInstance(appContext)

        val sessionConfig = SessionConfig(preview, imageCapture)

        try {
            cameraProvider.bindToLifecycle(
                lifecycleOwner,
                CameraSelector.DEFAULT_BACK_CAMERA,
                sessionConfig
            )

            awaitCancellation()
        } finally {
            cameraProvider.unbind(sessionConfig)
        }
    }

    fun takePhoto(
        context: Context,
        onPhotoSaved: (String) -> Unit,
        onError: (String) -> Unit
    ) {
        val photoDirectory = File(context.filesDir, "listing_photos")
        photoDirectory.mkdirs()

        val photoFile = File(
            photoDirectory,
            "listing_${System.currentTimeMillis()}.jpg"
        )

        val outputOptions =
            ImageCapture.OutputFileOptions.Builder(photoFile).build()

        imageCapture.takePicture(
            outputOptions,
            ContextCompat.getMainExecutor(context),
            object : ImageCapture.OnImageSavedCallback {

                override fun onImageSaved(
                    outputFileResults: ImageCapture.OutputFileResults
                ) {
                    onPhotoSaved(Uri.fromFile(photoFile).toString())
                }

                override fun onError(
                    exception: ImageCaptureException
                ) {
                    onError(exception.message ?: "Could not save photo")
                }
            }
        )
    }
}
