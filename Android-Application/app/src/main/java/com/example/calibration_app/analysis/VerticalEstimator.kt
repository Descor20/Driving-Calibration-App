package com.example.calibration_app.analysis

/*
 * Direction of the sky in the phone frame, whatever the mount angle.
 * The gyroscope follows the rotations at once, the accelerometer slowly corrects the drift.
 */
class VerticalEstimator {

    var up: Vector3? = null
        private set

    fun onAcceleration(acceleration: Vector3, seconds: Float) {
        val previous = up
        if (previous == null) {
            up = acceleration.normalized()
            return
        }
        val weight = seconds / (CORRECTION_SECONDS + seconds)
        up = (previous + (acceleration.normalized() - previous) * weight).normalized()
    }

    fun onRotation(rotation: Vector3, seconds: Float) {
        val previous = up ?: return
        // A direction fixed in the world turns the opposite way in the phone frame
        up = (previous - rotation.cross(previous) * seconds).normalized()
    }

    fun reset() {
        up = null
    }

    companion object {
        const val CORRECTION_SECONDS = 5f      // long, so a corner does not tilt the vertical
    }
}
