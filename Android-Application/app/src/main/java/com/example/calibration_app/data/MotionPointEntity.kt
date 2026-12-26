package com.example.calibration_app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/*
 * Movement at one instant of a trip, in m/s². Time since the start in ms.
 * Lateral: positive in a right turn. Longitudinal: positive when speeding up.
 */
@Entity(tableName = "motion_points")
data class MotionPointEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val tripId: Long = 0,
    val timeMs: Long,
    val lateral: Float,
    val longitudinal: Float
)
