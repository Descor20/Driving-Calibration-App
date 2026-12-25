package com.example.calibration_app.recording

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.mutableStateOf
import com.example.calibration_app.common.BaseActivity
import com.example.calibration_app.ui.theme.CalibrationTheme

class RecordingActivity : BaseActivity() {

    private val problem = mutableStateOf<Problem?>(null)

    private val permissionLauncher =
        registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) {
            record()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        problem.value = savedInstanceState?.getString("problem")?.let { Problem.valueOf(it) }

        setContent {
            CalibrationTheme {
                RecordingScreen(
                    problem.value,
                    { onStartClick() },
                    { RecordingService.stop(this) },
                    { fix() },
                    { finish() }
                )
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("problem", problem.value?.name)
    }

    // Back from the phone settings: forget the problem if it is solved
    override fun onResume() {
        super.onResume()
        val solved = when (problem.value) {
            Problem.LOCATION_DENIED, Problem.LOCATION_APPROXIMATE -> HasPreciseLocation(this)
            Problem.GPS_OFF -> IsGpsOn(this)
            null -> false
        }
        if (solved) problem.value = null
    }

    // ----- Start asks directly for what is missing, then records -----
    private fun onStartClick() {
        val missing = MissingPermissions(this)
        if (missing.isNotEmpty()) permissionLauncher.launch(missing)
        else record()
    }

    private fun record() {
        problem.value = when {
            !HasPreciseLocation(this) ->
                if (HasApproximateLocation(this)) Problem.LOCATION_APPROXIMATE else Problem.LOCATION_DENIED
            !IsGpsOn(this) -> Problem.GPS_OFF
            else -> null
        }
        if (problem.value == null) RecordingService.start(this)
    }

    private fun fix() {
        if (problem.value == Problem.GPS_OFF) OpenLocationSettings(this)
        else OpenAppSettings(this)
    }
}
