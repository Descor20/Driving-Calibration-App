package com.example.calibration_app.recording

import com.example.calibration_app.analysis.TurnMeasures

/* What the last recording measured */
data class TripResult(val durationMs: Long, val distance: Float, val samples: Int, val turns: TurnMeasures)
