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

/* Version 3: the speed during the trip */
val ADD_SPEED_POINTS = object : Migration(2, 3) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS speed_points (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "tripId INTEGER NOT NULL, timeMs INTEGER NOT NULL, speed REAL NOT NULL)"
        )
    }
}

/* Version 4: the movements during the trip */
val ADD_MOTION_POINTS = object : Migration(3, 4) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE IF NOT EXISTS motion_points (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                "tripId INTEGER NOT NULL, timeMs INTEGER NOT NULL, lateral REAL NOT NULL, longitudinal REAL NOT NULL)"
        )
    }
}

/* Version 5: braking, acceleration and score */
val ADD_SCORE = object : Migration(4, 5) {
    override fun migrate(db: SupportSQLiteDatabase) {
        for (column in listOf("brakings", "accelerations", "score", "calibrated")) {
            db.execSQL("ALTER TABLE trips ADD COLUMN $column INTEGER")
        }
    }
}
