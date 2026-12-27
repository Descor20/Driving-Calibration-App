package com.example.calibration_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/* Speed at one instant of a trip. Time since the start in ms, speed in m/s. */
@Entity(tableName = "speed_points")
data class SpeedPointEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val tripId: Long = 0,
    val timeMs: Long,
    val speed: Float
)
