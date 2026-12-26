package com.example.calibration_app

import com.example.calibration_app.analysis.ComputeScore
import com.example.calibration_app.analysis.DrivingAnalyzer
import com.example.calibration_app.analysis.SpeedChange
import com.example.calibration_app.analysis.Vector3
import org.junit.Assert.*
import org.junit.Test

/* Simulated drives at 50 Hz with a GPS position every second, phone mounted at an angle */
class DrivingAnalyzerTest {

    // The car seen from the phone: three orthogonal directions
    private val up = Vector3(0.2f, 0.8f, 0.56f).normalized()
    private val forward = Vector3(1f, 0f, 0f).let { it - up * it.dot(up) }.normalized()
    private val right = forward.cross(up).normalized()

    private var time = 1_000_000_000L
    private var speed = 15f
    private var gpsOn = true
    private val analyzer = DrivingAnalyzer()

    /* lateral is positive to the right */
    private fun drive(seconds: Float, longitudinal: Float = 0f, lateral: Float = 0f, shake: Vector3? = null) {
        repeat((seconds * 50).toInt()) {
            time += 20_000_000L
            speed += longitudinal * 0.02f
            if (gpsOn && time % 1_000_000_000L == 0L) analyzer.onSpeed(speed, time / 1_000_000L)
            analyzer.onAcceleration(up * 9.81f + forward * longitudinal + right * lateral, time)
            analyzer.onRotation(shake ?: up * (-lateral / speed), time)
        }
    }

    private fun calibrate() {
        drive(5f)
        repeat(3) {
            drive(3f, longitudinal = 1.5f)
            drive(3f)
            drive(3f, longitudinal = -1.5f)
            drive(3f)
        }
    }

    @Test
    fun gentleDrivingGivesNoEvent() {
        calibrate()
        drive(4f, lateral = 2f)
        drive(3f)
        drive(3f, longitudinal = -2f)
        drive(3f)
        val measures = analyzer.measures()
        assertTrue(measures.calibrated)
        assertEquals(0, measures.brakings + measures.accelerations + measures.sharpCorners)
        assertEquals(0f, measures.penalty, 0f)
    }

    @Test
    fun theThreeEventsAreCountedOnce() {
        calibrate()
        drive(2f, longitudinal = 4f)
        drive(4f)
        drive(2f, longitudinal = -4.5f)
        drive(4f)
        drive(3f, lateral = 4f)
        drive(3f)
        drive(3f, lateral = -4f)
        drive(3f)
        val measures = analyzer.measures()
        assertEquals(1, measures.accelerations)
        assertEquals(1, measures.brakings)
        assertEquals(2, measures.sharpCorners)
        assertEquals(4f, measures.maxLateral, 0.3f)
    }

    @Test
    fun longBrakingDoesNotTiltTheVertical() {
        calibrate()
        speed = 40f
        drive(3f)
        drive(8f, longitudinal = -4f)
        assertEquals(-4f, analyzer.longitudinal, 0.4f)
        assertEquals(1, analyzer.measures().brakings)
    }

    @Test
    fun accelerometerSeesBrakingBeforeTheGps() {
        calibrate()
        drive(0.8f, longitudinal = -5f)
        assertEquals(1, analyzer.measures().brakings)
    }

    @Test
    fun gpsIsUsedBeforeCalibration() {
        drive(5f)
        drive(2f, longitudinal = -4f)
        drive(3f)
        val measures = analyzer.measures()
        assertFalse(measures.calibrated)
        assertEquals(1, measures.brakings)
    }

    @Test
    fun handledPhoneForgetsItsCalibration() {
        calibrate()
        drive(1f, shake = Vector3(3f, 1f, 0f))
        analyzer.reset()
        drive(5f)
        assertFalse(analyzer.measures().calibrated)
        assertEquals(0, analyzer.measures().sharpCorners)
    }

    @Test
    fun nothingWithoutGps() {
        calibrate()
        gpsOn = false
        drive(5f)
        drive(3f, longitudinal = -5f)
        assertEquals(0, analyzer.measures().brakings)
    }

    @Test
    fun score() {
        assertEquals(100, ComputeScore(0f, 10_000f))
        assertEquals(90, ComputeScore(1f, 10_000f))
        assertEquals(80, ComputeScore(1f, 1_000f))       // short trips count as 5 km
        assertEquals(0, ComputeScore(50f, 1_000f))
    }

    @Test
    fun speedChangeFromTwoPositions() {
        val change = SpeedChange()
        change.onSpeed(10f, 1000L)
        change.onSpeed(12f, 2000L)
        assertEquals(2f, change.at(2500L), 0.01f)
        assertEquals(0f, change.at(9000L), 0.01f)
    }

    @Test
    fun touchingThePhoneToStopKeepsTheInformation() {
        calibrate()
        drive(1f, shake = Vector3(3f, 1f, 0f))
        assertTrue(analyzer.measures().calibrated)
    }

    @Test
    fun aPotholeKeepsTheCalibration() {
        calibrate()
        drive(0.1f, shake = Vector3(3f, 1f, 0f))
        drive(2f, longitudinal = -4f)
        analyzer.reset()                      // a new trip shows what is still known
        drive(1f)
        assertTrue(analyzer.measures().calibrated)
    }

    @Test
    fun calmTownDrivingCalibrates() {
        drive(5f)
        repeat(4) {
            drive(3f, longitudinal = 0.7f)
            drive(3f, longitudinal = -0.7f)
        }
        assertTrue(analyzer.measures().calibrated)
    }
}
