package com.example.calibration_app.stats

import androidx.compose.foundation.Canvas
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.unit.dp

/* The bottom line is zero, the top is the highest value */
@Composable
fun LineChart(values: List<Float>, modifier: Modifier = Modifier) {
    val color = MaterialTheme.colorScheme.secondary
    val axis = MaterialTheme.colorScheme.outlineVariant

    Canvas(modifier = modifier) {
        val radius = 4.dp.toPx()
        val width = size.width - 2 * radius
        val height = size.height - 2 * radius
        drawLine(axis, Offset(0f, size.height - radius), Offset(size.width, size.height - radius), 1.dp.toPx())

        val highest = (values.maxOrNull() ?: 0f).coerceAtLeast(0.001f)
        val points = values.mapIndexed { i, value ->
            val x = if (values.size == 1) width / 2 else width * i / (values.size - 1)
            Offset(radius + x, radius + height * (1 - value / highest))
        }
        for (i in 1 until points.size) {
            drawLine(color, points[i - 1], points[i], 2.dp.toPx())
        }
        for (point in points) {
            drawCircle(color, radius, point)
        }
    }
}
