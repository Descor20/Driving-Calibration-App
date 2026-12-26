package com.example.calibration_app.recording

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import com.example.calibration_app.settings.GetNotifications

/* Without notification, a screen going to sleep would cut the recording */
@Composable
fun KeepScreenOn() {
    val view = LocalView.current
    val needed = RecordingState.running && !GetNotifications(LocalContext.current)

    DisposableEffect(view, needed) {
        view.keepScreenOn = needed
        onDispose { view.keepScreenOn = false }
    }
}
