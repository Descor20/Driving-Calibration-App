package com.example.calibration_app.recording

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import com.example.calibration_app.R
import com.example.calibration_app.common.BaseActivity
import com.example.calibration_app.ui.theme.CalibrationTheme

class RecordingActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalibrationTheme {
                RecordingScreen(
                    { Toast.makeText(this, R.string.sensors_next, Toast.LENGTH_SHORT).show() },
                    { finish() }
                )
            }
        }
    }
}
