package com.example.calibration_app.data

import android.content.Context
import kotlin.concurrent.thread

/* The database cannot be used on the main thread */
fun SaveTrip(context: Context, trip: TripEntity) {
    thread { GetDatabase(context).trips().insert(trip) }.join()     // very short: the trip is saved at once
}

fun LoadTrips(context: Context, loaded: (List<TripEntity>) -> Unit) {
    val app = context.applicationContext
    thread { loaded(GetDatabase(app).trips().all()) }
}
