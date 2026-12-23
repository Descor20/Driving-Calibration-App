package com.example.calibration_app.home

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.calibration_app.R
import com.example.calibration_app.recording.RecordingContract
import com.example.calibration_app.ui.theme.CalibrationTheme

class HomeActivity : ComponentActivity() {

    private val recordingLauncher = registerForActivityResult(RecordingContract()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CalibrationTheme {
                HomeScreen(
                    HomeSummary(),
                    { recordingLauncher.launch(Unit) },
                    { soon() },     // method page
                    { soon() }      // settings page
                )
            }
        }
    }

    private fun soon() {
        Toast.makeText(this, R.string.coming_soon, Toast.LENGTH_SHORT).show()
    }
}
