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

@Composable
fun CameraPreviewScreen(viewModel: CameraPreviewViewModel,
                        modifier: Modifier = Modifier,
                        onPhotoSaved: (String) -> Unit,
                        onError: (String) -> Unit
) {

    val surfaceRequest by viewModel.surfaceRequests.collectAsState()

    val lifecycleOwner = LocalLifecycleOwner.current
    val context = LocalContext.current

    LaunchedEffect(lifecycleOwner) {
        viewModel.bindToCamera(
            context.applicationContext,
            lifecycleOwner
        )
    }
    Column(
        modifier = modifier
    ) {
        surfaceRequest?.let { request ->
            CameraXViewfinder(
                surfaceRequest = request,
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
            )
        }

        Button(
            onClick = {
                viewModel.takePhoto(
                    context = context,
                    onPhotoSaved = onPhotoSaved,
                    onError = onError
                )
            },
            enabled = surfaceRequest != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Take Photo")
        }
    }
}