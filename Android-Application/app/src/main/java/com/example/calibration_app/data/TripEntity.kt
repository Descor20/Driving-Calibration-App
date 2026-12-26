package com.example.calibration_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/*
 * One recorded trip. Distance in meters, speed in m/s, lateral acceleration in m/s²,
 * turn rate in rad/s, score out of 100. A null value was not measured when the trip was recorded.
 */
@Entity(tableName = "trips")
data class TripEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val startTime: Long,
    val durationMs: Long,
    val distance: Float,
    val maxSpeed: Float,
    val sharpCorners: Int? = null,
    val maxLateral: Float? = null,
    val maxTurnRate: Float? = null,
    val brakings: Int? = null,
    val accelerations: Int? = null,
    val score: Int? = null,
    val calibrated: Boolean? = null
)
