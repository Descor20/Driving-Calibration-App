package com.example.calibration_app.contact

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

@Composable
fun ContactScreen(status: SendStatus, send: (String, String) -> Unit, back: () -> Unit) {

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {
        ContactScreenPortrait(status, send, back)
    } else {
        ContactScreenLandscape(status, send, back)
    }
}
