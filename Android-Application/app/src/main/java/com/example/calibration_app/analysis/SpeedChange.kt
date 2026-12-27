package com.example.calibration_app.analysis

/* Acceleration and braking, from two GPS speeds. Positive when speeding up. */
class SpeedChange {

    private var speed = 0f
    private var time: Long? = null
    private var value = 0f

    fun onSpeed(metersPerSecond: Float, timeMs: Long) {
        val previous = time
        value = if (previous != null && timeMs - previous in 1..MAX_AGE_MS) {
            (metersPerSecond - speed) / ((timeMs - previous) / 1000f)
        } else 0f
        speed = metersPerSecond
        time = timeMs
    }

    /* Zero once the GPS is lost */
    fun at(timeMs: Long): Float {
        val last = time ?: return 0f
        return if (timeMs - last <= MAX_AGE_MS) value else 0f
    }

    companion object {
        const val MAX_AGE_MS = 3000L
    }
}
