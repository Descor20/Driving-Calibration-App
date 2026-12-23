package com.example.calibration_app.recording

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

@Composable
fun RecordingScreen(start: () -> Unit, back: () -> Unit) {

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {
        RecordingScreenPortrait(start, back)
    } else {
        RecordingScreenLandscape(start, back)
    }
}
