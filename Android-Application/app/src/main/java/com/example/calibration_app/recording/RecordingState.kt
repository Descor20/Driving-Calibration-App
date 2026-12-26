package com.example.calibration_app.recording

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.calibration_app.data.MotionPointEntity

/* Shared between the service and the recording page */
object RecordingState {
    var running by mutableStateOf(false)
    var startElapsed by mutableStateOf(0L)
    var lastFixElapsed by mutableStateOf(0L)
    var failed by mutableStateOf(false)
    var movement by mutableStateOf<MotionPointEntity?>(null)
    var result by mutableStateOf<TripResult?>(null)
}
