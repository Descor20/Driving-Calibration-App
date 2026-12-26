package com.example.calibration_app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface TripDao {
    @Insert
    fun insert(trip: TripEntity): Long

    @Query("SELECT * FROM trips WHERE id = :id")
    fun get(id: Long): TripEntity?

    // Oldest first
    @Query("SELECT * FROM trips ORDER BY startTime")
    fun all(): List<TripEntity>

    @Query("DELETE FROM trips WHERE id = :id")
    fun delete(id: Long)
}
