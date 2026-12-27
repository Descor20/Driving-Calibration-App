package com.example.calibration_app.analysis

/* A harsh event is a value staying above the threshold long enough */
class EventDetector {

    var count = 0
        private set

    private var above = 0f          // seconds spent above the threshold
    private var counted = false
    private var peak = 0f
    private var finished = 0f       // penalty of the events which are over

    /* Each event weighs its highest value divided by the threshold */
    val penalty: Float
        get() = finished + if (counted) peak / THRESHOLD else 0f

    fun add(strength: Float, seconds: Float) {
        if (strength > THRESHOLD) {
            above += seconds
            peak = maxOf(peak, strength)
            if (!counted && above >= MIN_SECONDS) {
                count++
                counted = true
            }
        } else if (!counted) {
            above = 0f
            peak = 0f
        } else if (strength < RELEASE) {      // the same event is counted once
            finished += peak / THRESHOLD
            above = 0f
            peak = 0f
            counted = false
        }
    }

    fun reset() {
        count = 0
        above = 0f
        counted = false
        peak = 0f
        finished = 0f
    }

    companion object {
        const val THRESHOLD = 3f        // m/s², from the specification
        const val RELEASE = 2f
        const val MIN_SECONDS = 0.4f
    }
}
