package com.example.calibration_app.stats

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import com.example.calibration_app.common.BaseActivity
import com.example.calibration_app.data.LoadTrips
import com.example.calibration_app.data.TripEntity
import com.example.calibration_app.ui.theme.CalibrationTheme

class StatsActivity : BaseActivity() {

    private val trips = mutableStateOf<List<TripEntity>>(emptyList())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalibrationTheme {
                StatsScreen(trips.value) { finish() }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        LoadTrips(this) { trips.value = it }
    }
}
