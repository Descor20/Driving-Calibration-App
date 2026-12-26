package com.example.calibration_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface MotionPointDao {
    @Insert
    fun insert(points: List<MotionPointEntity>)

    @Query("SELECT * FROM motion_points WHERE tripId = :tripId ORDER BY timeMs")
    fun ofTrip(tripId: Long): List<MotionPointEntity>

    @Query("DELETE FROM motion_points WHERE tripId = :tripId")
    fun delete(tripId: Long)
}
