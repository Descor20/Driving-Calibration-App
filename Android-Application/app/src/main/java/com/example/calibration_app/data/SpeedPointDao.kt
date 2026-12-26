package com.example.calibration_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface SpeedPointDao {
    @Insert
    fun insert(points: List<SpeedPointEntity>)

    @Query("SELECT * FROM speed_points WHERE tripId = :tripId ORDER BY timeMs")
    fun ofTrip(tripId: Long): List<SpeedPointEntity>

    @Query("DELETE FROM speed_points WHERE tripId = :tripId")
    fun delete(tripId: Long)
}
