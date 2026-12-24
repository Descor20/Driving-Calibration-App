package com.example.calibration_app.home

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableIntStateOf
import com.example.calibration_app.R
import com.example.calibration_app.common.BaseActivity
import com.example.calibration_app.profile.GetAccountCreation
import com.example.calibration_app.recording.GetTripCount
import com.example.calibration_app.recording.RecordingContract
import com.example.calibration_app.settings.SettingsContract
import com.example.calibration_app.ui.theme.CalibrationTheme

class HomeActivity : BaseActivity() {

    private val tripCount = mutableIntStateOf(0)

    private val recordingLauncher = registerForActivityResult(RecordingContract()) { }
    private val settingsLauncher = registerForActivityResult(SettingsContract()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val memberSince = GetAccountCreation(this)

        setContent {
            CalibrationTheme {
                HomeScreen(
                    HomeSummary(tripCount = tripCount.intValue),
                    memberSince,
                    { recordingLauncher.launch(Unit) },
                    { settingsLauncher.launch(Unit) },
                    { logout() }
                )
            }
        }
    }

    // The count changes after a recording
    override fun onResume() {
        super.onResume()
        tripCount.intValue = GetTripCount(this)
    }

    // There is no online account yet: nothing to disconnect from
    private fun logout() {
        Toast.makeText(this, R.string.no_online_account, Toast.LENGTH_SHORT).show()
    }
}
