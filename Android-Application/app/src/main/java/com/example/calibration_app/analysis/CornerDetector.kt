package com.example.calibration_app.analysis

/* A sharp corner is a lateral acceleration staying above the threshold long enough */
class CornerDetector {

    var count = 0
        private set

    private var above = 0f          // seconds spent above the threshold
    private var counted = false

    fun add(lateral: Float, seconds: Float) {
        if (lateral > THRESHOLD) {
            above += seconds
            if (!counted && above >= MIN_SECONDS) {
                count++
                counted = true
            }
        } else if (!counted) {
            above = 0f
        } else if (lateral < RELEASE) {      // the same corner is counted once
            above = 0f
            counted = false
        }
    }

    fun reset() {
        count = 0
        above = 0f
        counted = false
    }

    companion object {
        const val THRESHOLD = 3f        // m/s², from the specification
        const val RELEASE = 2f
        const val MIN_SECONDS = 0.4f
    }
}
