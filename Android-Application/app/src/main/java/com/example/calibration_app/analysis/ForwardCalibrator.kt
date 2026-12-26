package com.example.calibration_app.analysis

import kotlin.math.abs
import kotlin.math.sign

/*
 * Finds the front of the car in the phone frame, whatever the mount angle.
 * When the GPS speed changes while driving straight, the horizontal acceleration
 * of the accelerometer points forward (speeding up) or backward (braking).
 */
class ForwardCalibrator {

    var forward: Vector3? = null
        private set

    private var windowSum = ZERO
    private var windowTurn = 0f
    private var windowCount = 0

    private var total = ZERO
    private var totalNorm = 0f
    private var contributions = 0

    // Every motion sample between two GPS positions
    fun addSample(horizontal: Vector3, turnRate: Float) {
        windowSum += horizontal
        windowTurn += turnRate
        windowCount++
    }

    // One GPS position: speed change since the previous one
    fun addSpeedChange(speedChange: Float) {
        if (windowCount > 0 && abs(speedChange) >= MIN_SPEED_CHANGE) {
            val mean = windowSum * (1f / windowCount)
            val straight = abs(windowTurn / windowCount) < MAX_TURN_RATE

            if (straight && mean.norm() >= MIN_HORIZONTAL) {
                total += mean * sign(speedChange)
                totalNorm += mean.norm()
                contributions++
                // The contributions must agree with each other
                if (contributions >= MIN_CONTRIBUTIONS && total.norm() / totalNorm > MIN_AGREEMENT) {
                    forward = total.normalized()
                }
            }
        }
        windowSum = ZERO
        windowTurn = 0f
        windowCount = 0
    }

    /* The phone has moved: everything is wrong */
    fun reset() {
        forward = null
        windowSum = ZERO
        windowTurn = 0f
        windowCount = 0
        total = ZERO
        totalNorm = 0f
        contributions = 0
    }

    companion object {
        private val ZERO = Vector3(0f, 0f, 0f)
        const val MIN_SPEED_CHANGE = 0.5f    // m/s², ordinary town driving
        const val MAX_TURN_RATE = 0.06f      // rad/s
        const val MIN_HORIZONTAL = 0.4f      // m/s²
        const val MIN_CONTRIBUTIONS = 4
        const val MIN_AGREEMENT = 0.75f
    }
}
