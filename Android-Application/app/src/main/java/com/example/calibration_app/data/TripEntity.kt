package com.example.calibration_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/* One recorded trip. Distance in meters, speed in m/s. */
@Entity(tableName = "trips")
data class TripEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val startTime: Long,
    val durationMs: Long,
    val distance: Float,
    val maxSpeed: Float
)
