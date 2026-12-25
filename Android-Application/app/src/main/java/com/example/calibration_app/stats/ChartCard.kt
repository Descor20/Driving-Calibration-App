package com.example.calibration_app.stats

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/* Title, highest value and the curve, from the oldest trip to the newest */
@Composable
fun ChartCard(title: Int, values: List<Float>) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = stringResource(title), fontWeight = FontWeight.Bold)
            Text(text = "max " + FormatNumber(values.maxOrNull() ?: 0f), fontSize = 12.sp)
            Spacer(modifier = Modifier.height(8.dp))
            LineChart(values, Modifier.fillMaxWidth().height(120.dp))
        }
    }
}
