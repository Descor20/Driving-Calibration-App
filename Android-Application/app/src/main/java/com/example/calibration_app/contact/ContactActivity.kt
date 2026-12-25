package com.example.calibration_app.contact

import android.os.Bundle
import androidx.activity.compose.setContent
import com.example.calibration_app.common.BaseActivity
import com.example.calibration_app.ui.theme.CalibrationTheme

class ContactActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) ContactSender.reset()

        setContent {
            CalibrationTheme {
                ContactScreen(
                    ContactSender.status,
                    { email, message -> ContactSender.send(email, message) },
                    { finish() }
                )
            }
        }
    }
}
