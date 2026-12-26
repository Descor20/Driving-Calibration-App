package com.example.calibration_app.trip

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.compose.runtime.mutableStateOf
import com.example.calibration_app.common.BaseActivity
import com.example.calibration_app.data.DeleteTrip
import com.example.calibration_app.data.LoadTrip
import com.example.calibration_app.data.MotionPointEntity
import com.example.calibration_app.data.SpeedPointEntity
import com.example.calibration_app.data.TripEntity
import com.example.calibration_app.ui.theme.CalibrationTheme

class TripActivity : BaseActivity() {

    private val trip = mutableStateOf<TripEntity?>(null)
    private val points = mutableStateOf<List<SpeedPointEntity>>(emptyList())
    private val movements = mutableStateOf<List<MotionPointEntity>>(emptyList())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            CalibrationTheme {
                TripScreen(trip.value, points.value, movements.value,
                    { delete() }) { finish() }
            }
        }

        LoadTrip(this, intent.getLongExtra(TRIP_ID, 0L)) { loadedTrip, loadedPoints, loadedMovements ->
            runOnUiThread {
                points.value = loadedPoints
                movements.value = loadedMovements
                trip.value = loadedTrip
            }
        }
    }

    // Back to the list once the trip is gone
    private fun delete() {
        val id = trip.value?.id ?: return
        DeleteTrip(this, id) { runOnUiThread { finish() } }
    }

    companion object {
        const val TRIP_ID = "tripId"
    }
}
