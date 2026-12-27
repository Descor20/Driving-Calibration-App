package com.example.calibration_app.recording

import com.example.calibration_app.analysis.DrivingMeasures

/* What the last recording measured */
data class TripResult(
    val durationMs: Long,
    val distance: Float,
    val samples: Int,
    val measures: DrivingMeasures,
    val score: Int
)
