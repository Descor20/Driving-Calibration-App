package com.example.calibration_app.analysis

/*
 * What the three sensors told about one trip. Lateral in m/s², turn rate in rad/s.
 * calibrated: braking and acceleration come from the accelerometer, not only from the GPS.
 */
data class DrivingMeasures(
    val brakings: Int,
    val accelerations: Int,
    val sharpCorners: Int,
    val maxLateral: Float,
    val maxTurnRate: Float,
    val penalty: Float,
    val calibrated: Boolean
)
