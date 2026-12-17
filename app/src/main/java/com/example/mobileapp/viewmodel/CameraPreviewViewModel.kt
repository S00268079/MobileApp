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
    suspend fun bindToCamera(
        appContext: Context,
        lifecycleOwner: LifecycleOwner
    ) {
        val cameraProvider =
            ProcessCameraProvider.awaitInstance(appContext)

        val sessionConfig = SessionConfig(preview)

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
}
