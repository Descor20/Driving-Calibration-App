package com.example.calibration_app.stats

import com.example.calibration_app.data.TripEntity

fun Kilometers(meters: Float): Float = meters / 1000f

fun Minutes(millis: Long): Float = millis / 60000f

fun KmPerHour(metersPerSecond: Float): Float = metersPerSecond * 3.6f

fun DegreesPerSecond(radiansPerSecond: Float): Float = Math.toDegrees(radiansPerSecond.toDouble()).toFloat()

/* Average speed in km/h, stops included */
fun AverageSpeed(trip: TripEntity): Float =
    if (trip.durationMs <= 0) 0f else KmPerHour(trip.distance / (trip.durationMs / 1000f))
