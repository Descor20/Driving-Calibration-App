package com.example.calibration_app.data

import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

/* Version 2: the gyroscope measures. The trips already recorded are kept. */
val ADD_TURN_MEASURES = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE trips ADD COLUMN sharpCorners INTEGER")
        db.execSQL("ALTER TABLE trips ADD COLUMN maxLateral REAL")
        db.execSQL("ALTER TABLE trips ADD COLUMN maxTurnRate REAL")
    }
}
