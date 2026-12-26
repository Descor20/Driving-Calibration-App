package com.example.calibration_app.data

import android.content.Context
import kotlin.concurrent.thread

/* The database cannot be used on the main thread */
fun SaveTrip(context: Context, trip: TripEntity, points: List<SpeedPointEntity>,
             movements: List<MotionPointEntity>) {
    thread {
        val database = GetDatabase(context)
        database.runInTransaction {
            val id = database.trips().insert(trip)
            database.speedPoints().insert(points.map { it.copy(tripId = id) })
            database.motionPoints().insert(movements.map { it.copy(tripId = id) })
        }
    }.join()     // very short: the trip is saved at once
}

fun LoadTrips(context: Context, loaded: (List<TripEntity>) -> Unit) {
    val app = context.applicationContext
    thread { loaded(GetDatabase(app).trips().all()) }
}

fun LoadTrip(context: Context, id: Long, 
             loaded: (TripEntity?, List<SpeedPointEntity>, List<MotionPointEntity>) -> Unit) {
    val app = context.applicationContext
    thread {
        val database = GetDatabase(app)
        loaded(database.trips().get(id), database.speedPoints().ofTrip(id),
            database.motionPoints().ofTrip(id))
    }
}
