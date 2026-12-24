package com.example.calibration_app.settings

import android.content.res.Configuration
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalConfiguration

@Composable
fun SettingsScreen(language: String, setLanguage: (String) -> Unit, dark: Boolean, setDark: (Boolean) -> Unit, notifications: Boolean, setNotifications: (Boolean) -> Unit, support: () -> Unit, back: () -> Unit) {

    val configuration = LocalConfiguration.current
    val isPortrait = configuration.orientation == Configuration.ORIENTATION_PORTRAIT

    if (isPortrait) {
        SettingsScreenPortrait(language, setLanguage, dark, setDark, notifications, setNotifications, support, back)
    } else {
        SettingsScreenLandscape(language, setLanguage, dark, setDark, notifications, setNotifications, support, back)
    }
}
