package com.example.calibration_app.analysis

/* What the gyroscope told about one trip: count, m/s², rad/s */
data class TurnMeasures(val sharpCorners: Int, val maxLateral: Float, val maxTurnRate: Float)
