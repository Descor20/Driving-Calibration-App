package com.example.calibration_app.recording

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

@Composable
fun RecordingScreen(problem: Problem?, start: () -> Unit, stop: () -> Unit, fix: () -> Unit, back: () -> Unit) {

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    KeepScreenOn()

    if (isPortrait) {
        RecordingScreenPortrait(problem, start, stop, fix, back)
    } else {
        RecordingScreenLandscape(problem, start, stop, fix, back)
    }
}
