package com.example.calibration_app.analysis

import kotlin.math.abs

/*
 * Accelerometer + gyroscope + GPS -> harsh events. Plain Kotlin, no Android, so it can be tested.
 * Turns: gyroscope x GPS speed, confirmed by the accelerometer.
 * Braking and acceleration: accelerometer once the front of the car is known, GPS before.
 */
class DrivingAnalyzer {

    private val vertical = VerticalEstimator()
    private val calibrator = ForwardCalibrator()
    private val gpsChange = SpeedChange()

    private val braking = EventDetector()
    private val acceleration = EventDetector()
    private val cornering = EventDetector()

    private var lastAcceleration = 0L
    private var lastRotation = 0L

    private var speed = 0f
    private var speedAge = Float.MAX_VALUE
    private var change = 0f                       // from the GPS, m/s²
    private var handled = 0f                      // seconds still ignored after the phone was touched
    private var fastRotation = 0f                 // seconds spent turning too fast for a car
    private var calibratedDuringTrip = false      // kept even if the phone is touched before Stop

    private var turnRate = 0f                     // filtered, against road vibrations
    private var horizontal = Vector3(0f, 0f, 0f)  // filtered too
    private var maxLateral = 0f
    private var maxTurnRate = 0f

    /* Movement now, in m/s²: positive in a right turn */
    var lateral = 0f
        private set

    /* Positive when speeding up, negative when braking */
    var longitudinal = 0f
        private set

    fun onSpeed(metersPerSecond: Float, timeMs: Long) {
        speed = metersPerSecond
        speedAge = 0f
        gpsChange.onSpeed(metersPerSecond, timeMs)
        change = gpsChange.at(timeMs)
        calibrator.addSpeedChange(change)
    }

    fun onAcceleration(measured: Vector3, timeNs: Long) {
        val seconds = elapsed(lastAcceleration, timeNs)
        lastAcceleration = timeNs
        if (handled > 0f) return

        val steady = speedAge > MAX_SPEED_AGE || (abs(change) < STEADY && abs(turnRate) * speed < STEADY)
        vertical.onAcceleration(measured, seconds, steady)
        val up = vertical.up ?: return

        // Gravity is vertical: what is horizontal is the movement of the car
        val flat = measured - up * measured.dot(up)
        horizontal += (flat - horizontal) * (seconds / (FILTER_SECONDS + seconds))
        calibrator.addSample(flat, turnRate)
    }

    fun onRotation(rotation: Vector3, timeNs: Long) {
        val seconds = elapsed(lastRotation, timeNs)
        lastRotation = timeNs
        speedAge += seconds

        // No car turns that fast: the phone is being moved, start again.
        // A shorter jolt is a pothole and changes nothing.
        if (rotation.norm() > HANDLING_RATE) {
            fastRotation += seconds
            if (fastRotation >= HANDLING_SECONDS) forget()
            return
        }
        fastRotation = 0f
        vertical.onRotation(rotation, seconds)
        if (handled > 0f) {
            handled -= seconds
            return
        }

        val up = vertical.up ?: return
        turnRate += (rotation.dot(up) - turnRate) * (seconds / (FILTER_SECONDS + seconds))

        // Without a recent speed, the movements say nothing about the driving
        val current = if (speedAge <= MAX_SPEED_AGE) speed else 0f
        val forward = calibrator.forward

        // A positive rotation around the sky is a left turn
        val turning = -turnRate * current
        if (forward == null) {
            lateral = turning
            longitudinal = if (speedAge <= MAX_SPEED_AGE) change else 0f
        } else {
            val right = forward.cross(up).normalized()
            lateral = if (current > 0f) (turning + horizontal.dot(right)) / 2 else 0f
            longitudinal = horizontal.dot(forward)
            calibratedDuringTrip = true
        }
        detect(current, seconds)
    }

    private fun detect(current: Float, seconds: Float) {
        // A phone shaken in a parked car is not an event
        val driving = current >= MIN_SPEED
        braking.add(if (driving) -longitudinal else 0f, seconds)
        acceleration.add(if (driving) longitudinal else 0f, seconds)
        cornering.add(if (driving) abs(lateral) else 0f, seconds)

        if (!driving) return
        if (abs(lateral) > maxLateral) maxLateral = abs(lateral)
        if (abs(turnRate) > maxTurnRate) maxTurnRate = abs(turnRate)
    }

    private fun forget() {
        handled = SETTLE_SECONDS
        turnRate = 0f
        lateral = 0f
        longitudinal = 0f
        horizontal = Vector3(0f, 0f, 0f)
        vertical.reset()
        calibrator.reset()
    }

    /* A new trip. The vertical and the front stay: the phone has not moved. */
    fun reset() {
        braking.reset()
        acceleration.reset()
        cornering.reset()
        maxLateral = 0f
        maxTurnRate = 0f
        calibratedDuringTrip = false
    }

    fun measures() = DrivingMeasures(
        braking.count, acceleration.count, cornering.count, maxLateral, maxTurnRate,
        braking.penalty + acceleration.penalty + cornering.penalty,
        calibratedDuringTrip
    )

    // Seconds between two samples, zero for the first one or after a hole
    private fun elapsed(previousNs: Long, timeNs: Long): Float {
        val seconds = (timeNs - previousNs) / 1e9f
        return if (previousNs == 0L || seconds < 0f || seconds > 1f) 0f else seconds
    }

    companion object {
        const val FILTER_SECONDS = 0.3f
        const val HANDLING_RATE = 2.5f     // rad/s
        const val HANDLING_SECONDS = 0.2f
        const val SETTLE_SECONDS = 3f
        const val MAX_SPEED_AGE = 3f
        const val MIN_SPEED = 2.8f         // m/s, about 10 km/h
        const val STEADY = 0.5f            // m/s²
    }
}
