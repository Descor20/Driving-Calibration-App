package com.example.calibration_app.analysis

import kotlin.math.max
import kotlin.math.roundToInt

/*
 * PROVISIONAL formula, the specification does not define the score yet.
 * 100, minus 10 points per harsh event (weighted by its strength) for 10 km.
 */
private const val POINTS_PER_EVENT = 10f
private const val MIN_DISTANCE_KM = 5f      // a short trip is not punished too much

fun ComputeScore(penalty: Float, distanceMeters: Float): Int {
    val per10Km = 10f / max(distanceMeters / 1000f, MIN_DISTANCE_KM)
    return (100f - POINTS_PER_EVENT * penalty * per10Km).roundToInt().coerceIn(0, 100)
}
