package com.example.calibration_app.home

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import com.example.calibration_app.R
import com.example.calibration_app.common.BaseActivity
import com.example.calibration_app.profile.GetAccountCreation
import com.example.calibration_app.data.LoadTrips
import com.example.calibration_app.data.TripEntity
import com.example.calibration_app.recording.RecordingContract
import com.example.calibration_app.settings.SettingsContract
import com.example.calibration_app.stats.StatsContract
import com.example.calibration_app.trip.TripContract
import com.example.calibration_app.ui.theme.CalibrationTheme

class HomeActivity : BaseActivity() {

    private val trips = mutableStateOf<List<TripEntity>>(emptyList())
    private val tripLauncher = registerForActivityResult(TripContract()) { }
    private val statsLauncher = registerForActivityResult(StatsContract()) { }

    private val recordingLauncher = registerForActivityResult(RecordingContract()) { }
    private val settingsLauncher = registerForActivityResult(SettingsContract()) { }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val memberSince = GetAccountCreation(this)

        setContent {
            CalibrationTheme {
                HomeScreen(
                    HomeSummary(
                        tripCount = trips.value.size,
                        recent = trips.value.takeLast(3).reversed(),
                        totalKm = trips.value.sumOf { it.distance.toDouble() } / 1000.0,
                        lastScore = trips.value.lastOrNull { it.score != null }?.score,
                        braking = trips.value.sumOf { it.brakings ?: 0 },
                        acceleration = trips.value.sumOf { it.accelerations ?: 0 },
                        cornering = trips.value.sumOf { it.sharpCorners ?: 0 }
                    ),
                    memberSince,
                    { recordingLauncher.launch(Unit) },
                    { statsLauncher.launch(Unit) },
                    { settingsLauncher.launch(Unit) },
                    { logout() },
                    { tripLauncher.launch(it) }
                )
            }
        }
    }

    // The trips change after a recording
    override fun onResume() {
        super.onResume()
        LoadTrips(this) { trips.value = it }
    }

    // There is no online account yet: nothing to disconnect from
    private fun logout() {
        Toast.makeText(this, R.string.no_online_account, Toast.LENGTH_SHORT).show()
    }
}
