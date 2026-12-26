package com.example.calibration_app.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import kotlin.math.hypot

/* The edge of the dial, in m/s². The inner ring is the harsh threshold. */
private const val FULL_SCALE = 6f
private const val THRESHOLD = 3f

/*
 * Crosshair like a joystick calibration screen. Right and left are the turns,
 * up is speeding up, down is braking. Values are (lateral, longitudinal) in m/s².
 */
@Composable
fun GyroDial(
    current: Pair<Float, Float>,
    modifier: Modifier = Modifier,
    history: List<Pair<Float, Float>> = emptyList(),
    trail: List<Pair<Float, Float>> = emptyList()
) {
    val line = MaterialTheme.colorScheme.secondary
    val ring = MaterialTheme.colorScheme.outline

    Canvas(modifier = modifier.aspectRatio(1f)) {
        val radius = size.minDimension / 2 - 8.dp.toPx()

        // A value outside the scale stays on the edge
        fun position(value: Pair<Float, Float>): Offset {
            val x = value.first / FULL_SCALE
            val y = value.second / FULL_SCALE
            val shrink = 1f / hypot(x, y).coerceAtLeast(1f)
            return Offset(center.x + x * shrink * radius, center.y - y * shrink * radius)
        }

        drawCircle(ring, radius, center, style = Stroke(2.dp.toPx()))
        drawCircle(ring, radius * THRESHOLD / FULL_SCALE, center, style = Stroke(1.dp.toPx()))
        drawLine(line, Offset(center.x - radius, center.y), Offset(center.x + radius, center.y), 2.dp.toPx())
        drawLine(line, Offset(center.x, center.y - radius), Offset(center.x, center.y + radius), 2.dp.toPx())

        for (value in history) {
            drawCircle(line.copy(alpha = 0.15f), 2.dp.toPx(), position(value))
        }
        for (i in 1 until trail.size) {
            drawLine(line.copy(alpha = i.toFloat() / trail.size), position(trail[i - 1]), position(trail[i]), 3.dp.toPx())
        }
        drawCircle(line, 7.dp.toPx(), position(current))
    }
}
