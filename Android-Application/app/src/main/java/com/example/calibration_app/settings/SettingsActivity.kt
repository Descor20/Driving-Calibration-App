package com.example.calibration_app.settings

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import com.example.calibration_app.common.BaseActivity
import com.example.calibration_app.contact.ContactContract
import com.example.calibration_app.ui.theme.CalibrationTheme

class SettingsActivity : BaseActivity() {

    private val contactLauncher = registerForActivityResult(ContactContract()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalibrationTheme {
                var notifications by remember { mutableStateOf(GetNotifications(this)) }

                SettingsScreen(
                    GetLanguage(this),
                    { SetLanguage(this, it); recreate() },
                    GetDarkMode(this),
                    { SetDarkMode(this, it); recreate() },
                    notifications,
                    { notifications = it; SetNotifications(this, it) },
                    { contactLauncher.launch(Unit) },
                    { finish() }
                )
            }
        }
    }
}
