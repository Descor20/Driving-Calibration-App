package com.example.calibration_app.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [TripEntity::class, SpeedPointEntity::class, MotionPointEntity::class], version = 5, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun trips(): TripDao
    abstract fun speedPoints(): SpeedPointDao
    abstract fun motionPoints(): MotionPointDao
}

private var database: AppDatabase? = null

@Synchronized
fun GetDatabase(context: Context): AppDatabase = database
    ?: Room.databaseBuilder(context.applicationContext, AppDatabase::class.java, "trips.db")
        .addMigrations(ADD_TURN_MEASURES, ADD_SPEED_POINTS, ADD_MOTION_POINTS, ADD_SCORE)
        .build()
        .also { database = it }
