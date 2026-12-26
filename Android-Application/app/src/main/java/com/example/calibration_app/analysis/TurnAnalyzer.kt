package com.example.calibration_app.analysis

import kotlin.math.abs

/*
 * Gyroscope + GPS speed -> corners. Plain Kotlin, no Android, so it can be tested.
 * Lateral acceleration = speed x rotation around the vertical.
 */
class TurnAnalyzer {

    private val vertical = VerticalEstimator()
    private val corners = CornerDetector()

    private var lastAcceleration = 0L
    private var lastRotation = 0L

    private var speed = 0f
    private var speedAge = Float.MAX_VALUE
    private var handled = 0f        // seconds still ignored after the phone was touched

    private var turnRate = 0f       // filtered, against road vibrations
    private var maxLateral = 0f
    private var maxTurnRate = 0f

    /* Lateral acceleration now, in m/s²: positive in a right turn */
    var lateral = 0f
        private set

    fun onSpeed(metersPerSecond: Float) {
        speed = metersPerSecond
        speedAge = 0f
    }

    fun onAcceleration(acceleration: Vector3, timeNs: Long) {
        val seconds = elapsed(lastAcceleration, timeNs)
        lastAcceleration = timeNs
        vertical.onAcceleration(acceleration, seconds)
    }

    fun onRotation(rotation: Vector3, timeNs: Long) {
        val seconds = elapsed(lastRotation, timeNs)
        lastRotation = timeNs
        speedAge += seconds

        // No car turns that fast: the phone is being moved, find the vertical again
        if (rotation.norm() > HANDLING_RATE) {
            handled = SETTLE_SECONDS
            turnRate = 0f
            lateral = 0f
            vertical.reset()
            return
        }
        vertical.onRotation(rotation, seconds)
        if (handled > 0f) {
            handled -= seconds
            return
        }

        val up = vertical.up ?: return
        val weight = seconds / (FILTER_SECONDS + seconds)
        turnRate += (rotation.dot(up) - turnRate) * weight

        // Without a recent speed, a rotation says nothing about the driving
        val current = if (speedAge <= MAX_SPEED_AGE) speed else 0f
        // A positive rotation around the sky is a left turn
        lateral = -turnRate * current
        val strength = abs(lateral)
        corners.add(strength, seconds)

        if (strength > maxLateral) maxLateral = strength
        if (current >= MIN_SPEED && abs(turnRate) > maxTurnRate) maxTurnRate = abs(turnRate)
    }

    /* A new trip. The vertical stays: the phone has not moved. */
    fun reset() {
        corners.reset()
        maxLateral = 0f
        maxTurnRate = 0f
    }

    fun measures() = TurnMeasures(corners.count, maxLateral, maxTurnRate)

    // Seconds between two samples, zero for the first one or after a hole
    private fun elapsed(previousNs: Long, timeNs: Long): Float {
        val seconds = (timeNs - previousNs) / 1e9f
        return if (previousNs == 0L || seconds < 0f || seconds > 1f) 0f else seconds
    }

    companion object {
        const val FILTER_SECONDS = 0.3f
        const val HANDLING_RATE = 2.5f     // rad/s
        const val SETTLE_SECONDS = 3f
        const val MAX_SPEED_AGE = 3f
        const val MIN_SPEED = 2.8f         // m/s, about 10 km/h
    }
}
