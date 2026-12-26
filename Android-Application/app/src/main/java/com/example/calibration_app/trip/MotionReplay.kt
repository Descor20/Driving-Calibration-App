package com.example.calibration_app.trip

import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.calibration_app.data.MotionPointEntity
import com.example.calibration_app.ui.components.GyroDial
import com.example.calibration_app.ui.components.MovementLabel

private const val TRAIL_POINTS = 15          // 3 seconds
private const val MAX_GAP_MS = 2000L

/* Plays the movements of the trip again. All of them stay visible as faint dots. */
@Composable
fun MotionReplay(points: List<MotionPointEntity>) {
    val end = points.last().timeMs
    var position by rememberSaveable { mutableStateOf(0L) }
    var playing by rememberSaveable { mutableStateOf(false) }
    var rate by rememberSaveable { mutableStateOf(1) }

    LaunchedEffect(playing, rate) {
        var last = withFrameMillis { it }
        while (playing) {
            val now = withFrameMillis { it }
            position = (position + (now - last) * rate).coerceAtMost(end)
            last = now
            if (position >= end) playing = false
        }
    }

    // Last point at or before the position
    val found = points.binarySearchBy(position) { it.timeMs }
    val index = if (found >= 0) found else -found - 2
    val point = points.getOrNull(index)?.takeIf { position - it.timeMs <= MAX_GAP_MS }
    val current = if (point == null) 0f to 0f else point.lateral to point.longitudinal

    val history = remember(points) { points.map { it.lateral to it.longitudinal } }
    val trail = history.subList((index - TRAIL_POINTS + 1).coerceAtLeast(0), (index + 1).coerceAtLeast(0))

    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
        GyroDial(current, Modifier.widthIn(max = 320.dp).fillMaxWidth(), history, trail)
        MovementLabel(current)
        ReplayControls(
            position, end, playing, rate,
            play = {
                if (position >= end) position = 0L      // start over
                playing = !playing
            },
            seek = { position = it },
            nextRate = { rate = if (rate >= 16) 1 else rate * 4 }
        )
    }
}
