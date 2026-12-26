package com.example.calibration_app.stats

import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calibration_app.data.TripEntity

/* One trip visible at a time, the bar on the right goes through the others */
@Composable
fun TripScroller(trips: List<TripEntity>, open: (Long) -> Unit) {
    if (trips.isEmpty()) return

    val state = rememberLazyListState()
    // Grows with the text size of the phone
    val height = with(LocalDensity.current) { 104.sp.toDp() }

    Row(modifier = Modifier.fillMaxWidth().height(height)) {
        LazyColumn(
            state = state,
            flingBehavior = rememberSnapFlingBehavior(state),
            modifier = Modifier.weight(1f).fillMaxHeight()
        ) {
            items(trips, key = { it.id }) { trip ->
                TripRow(trip, open, Modifier.fillParentMaxHeight())
            }
        }
        if (trips.size > 1) {
            Spacer(modifier = Modifier.width(4.dp))
            ScrollBar(state, trips.size)
        }
    }
}
