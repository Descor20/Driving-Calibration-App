package com.example.calibration_app.analysis

import kotlin.math.abs

/*
 * Direction of the sky in the phone frame, whatever the mount angle.
 * The gyroscope follows the rotations at once. The accelerometer corrects the drift,
 * only when the car neither brakes, speeds up nor turns: otherwise it does not point to the sky.
 */
class VerticalEstimator {

    var up: Vector3? = null
        private set

    private var smoothed: Vector3? = null      // without the road vibrations

    fun onAcceleration(acceleration: Vector3, seconds: Float, steadyCar: Boolean) {
        val last = smoothed ?: acceleration
        val calm = last + (acceleration - last) * (seconds / (SMOOTHING_SECONDS + seconds))
        smoothed = calm

        val previous = up
        if (previous == null) {
            up = calm.normalized()
            return
        }
        if (!steadyCar || abs(calm.norm() - GRAVITY) > GRAVITY_MARGIN) return

        val weight = seconds / (CORRECTION_SECONDS + seconds)
        up = (previous + (calm.normalized() - previous) * weight).normalized()
    }

    fun onRotation(rotation: Vector3, seconds: Float) {
        val previous = up ?: return
        // A direction fixed in the world turns the opposite way in the phone frame
        up = (previous - rotation.cross(previous) * seconds).normalized()
    }

    fun reset() {
        up = null
        smoothed = null
    }

    companion object {
        const val CORRECTION_SECONDS = 5f
        const val SMOOTHING_SECONDS = 0.5f
        const val GRAVITY = 9.81f
        const val GRAVITY_MARGIN = 0.4f
    }
}
