package com.example.calibration_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/*
 * One recorded trip. Distance in meters, speed in m/s, lateral acceleration in m/s²,
 * turn rate in rad/s. The last three are null for trips recorded before the gyroscope was used.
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
    val maxTurnRate: Float? = null
)
