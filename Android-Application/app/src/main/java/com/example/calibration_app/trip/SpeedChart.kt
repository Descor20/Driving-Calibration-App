package com.example.calibration_app.trip

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R
import com.example.calibration_app.common.FormatDuration
import com.example.calibration_app.data.SpeedPointEntity
import com.example.calibration_app.stats.FormatNumber
import com.example.calibration_app.stats.KmPerHour

/* No line is drawn over a longer hole: the GPS was lost */
private const val MAX_GAP_MS = 5000L

/* Speed against time, from the start to the end of the trip */
@Composable
fun SpeedChart(durationMs: Long, points: List<SpeedPointEntity>) {
    val color = MaterialTheme.colorScheme.secondary
    val grid = MaterialTheme.colorScheme.outlineVariant
    val highest = points.maxOf { KmPerHour(it.speed) }.coerceAtLeast(1f)
    val end = maxOf(durationMs, points.last().timeMs, 1L)

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = stringResource(R.string.chart_speed), fontWeight = FontWeight.Bold)
            Text(text = "max " + FormatNumber(highest), fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
            Canvas(modifier = Modifier.fillMaxWidth().height(180.dp)) {
                // Top, middle and zero
                for (y in listOf(0f, size.height / 2, size.height)) {
                    drawLine(grid, Offset(0f, y), Offset(size.width, y), 1.dp.toPx())
                }
                fun position(point: SpeedPointEntity) = Offset(
                    size.width * point.timeMs / end,
                    size.height * (1 - KmPerHour(point.speed) / highest)
                )
                for (i in 1 until points.size) {
                    if (points[i].timeMs - points[i - 1].timeMs <= MAX_GAP_MS) {
                        drawLine(color, position(points[i - 1]), position(points[i]), 2.dp.toPx())
                    }
                }
                if (points.size == 1) drawCircle(color, 4.dp.toPx(), position(points[0]))
            }
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(text = FormatDuration(0L), fontSize = 12.sp)
                Text(text = FormatDuration(end), fontSize = 12.sp)
            }
        }
    }
}
