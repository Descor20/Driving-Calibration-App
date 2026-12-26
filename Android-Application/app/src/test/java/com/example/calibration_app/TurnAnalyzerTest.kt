package com.example.calibration_app

import com.example.calibration_app.analysis.SpeedChange
import com.example.calibration_app.analysis.TurnAnalyzer
import com.example.calibration_app.analysis.TurnMeasures
import com.example.calibration_app.analysis.Vector3
import org.junit.Assert.assertEquals
import org.junit.Test

/* Simulated drives at 50 Hz, with a phone mounted at an angle */
class TurnAnalyzerTest {

    // Sky direction in the phone frame: leaning back and slightly sideways
    private val up = Vector3(0.2f, 0.8f, 0.56f).normalized()
    private var time = 1_000_000_000L
    private val analyzer = TurnAnalyzer()

    private fun drive(seconds: Float, speed: Float?, turnRate: Float, rotation: Vector3 = up * turnRate) {
        repeat((seconds * 50).toInt()) { i ->
            time += 20_000_000L
            if (speed != null && i % 50 == 0) analyzer.onSpeed(speed)
            analyzer.onAcceleration(up * 9.81f, time)
            analyzer.onRotation(rotation, time)
        }
    }

    private fun measures(): TurnMeasures = analyzer.measures()

    @Test
    fun gentleTurnIsNotSharp() {
        drive(5f, 10f, 0f)
        drive(4f, 10f, 0.2f)                 // 2 m/s²
        assertEquals(0, measures().sharpCorners)
        assertEquals(2f, measures().maxLateral, 0.1f)
    }

    @Test
    fun eachSharpTurnIsCountedOnce() {
        drive(5f, 10f, 0f)
        drive(4f, 10f, 0.45f)                // 4.5 m/s²
        drive(4f, 10f, 0f)
        drive(4f, 10f, -0.4f)                // the other side
        drive(2f, 10f, 0f)
        assertEquals(2, measures().sharpCorners)
        assertEquals(4.5f, measures().maxLateral, 0.2f)
        assertEquals(0.45f, measures().maxTurnRate, 0.02f)
    }

    @Test
    fun shortShakeIsIgnored() {
        drive(5f, 10f, 0f)
        drive(0.2f, 10f, 0.6f)
        drive(2f, 10f, 0f)
        assertEquals(0, measures().sharpCorners)
    }

    @Test
    fun handledPhoneIsIgnored() {
        drive(5f, 15f, 0f)
        drive(1f, 15f, 0f, Vector3(3f, 1f, 0f))
        drive(2f, 15f, 0.5f)
        assertEquals(0, measures().sharpCorners)
    }

    @Test
    fun rotationWithoutRecentSpeedIsIgnored() {
        drive(5f, 10f, 0f)
        drive(5f, null, 0f)                  // GPS lost
        drive(3f, null, 0.6f)
        assertEquals(0, measures().sharpCorners)
    }

    @Test
    fun rightTurnIsPositive() {
        drive(5f, 10f, 0f)
        drive(3f, 10f, -0.3f)                // clockwise seen from the sky
        assertEquals(3f, analyzer.lateral, 0.1f)
    }

    @Test
    fun speedChangeGivesBrakingAndAcceleration() {
        val change = SpeedChange()
        change.onSpeed(10f, 1000L)
        change.onSpeed(12f, 2000L)
        assertEquals(2f, change.at(2500L), 0.01f)
        change.onSpeed(8f, 3000L)
        assertEquals(-4f, change.at(3000L), 0.01f)
        assertEquals(0f, change.at(9000L), 0.01f)      // GPS lost
    }
}
