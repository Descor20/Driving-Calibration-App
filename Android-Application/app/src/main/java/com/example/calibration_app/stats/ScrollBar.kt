package com.example.calibration_app.stats

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

/* Shows where we are in the list. Drag or tap it to move. */
@Composable
fun ScrollBar(state: LazyListState, count: Int) {
    val scope = rememberCoroutineScope()
    val track = MaterialTheme.colorScheme.outlineVariant
    val thumb = MaterialTheme.colorScheme.secondary

    fun goTo(y: Float, height: Int) {
        val index = (y / height * count).toInt().coerceIn(0, count - 1)
        scope.launch { state.scrollToItem(index) }
    }

    Canvas(
        modifier = Modifier
            .width(24.dp)                    // wide enough for a finger
            .fillMaxHeight()
            .pointerInput(count) { detectTapGestures { goTo(it.y, size.height) } }
            .pointerInput(count) {
                detectVerticalDragGestures { change, _ ->
                    change.consume()
                    goTo(change.position.y, size.height)
                }
            }
    ) {
        val width = 6.dp.toPx()
        val left = (size.width - width) / 2
        val corner = CornerRadius(width / 2)
        val length = (size.height / count).coerceAtLeast(16.dp.toPx())

        // Position between the first trip (0) and the last one (1)
        val item = state.layoutInfo.visibleItemsInfo.firstOrNull()?.size ?: 1
        val scrolled = state.firstVisibleItemIndex + state.firstVisibleItemScrollOffset.toFloat() / item
        val progress = (scrolled / (count - 1).coerceAtLeast(1)).coerceIn(0f, 1f)

        drawRoundRect(track, Offset(left, 0f), Size(width, size.height), corner)
        drawRoundRect(thumb, Offset(left, (size.height - length) * progress), Size(width, length), corner)
    }
}
