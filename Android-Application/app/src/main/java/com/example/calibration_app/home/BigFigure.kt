package com.example.calibration_app.home

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BigFigure(value: String, unit: String) {
    Row {
        Text(
            text = value,
            style = TextStyle(fontSize = 40.sp, fontWeight = FontWeight.ExtraBold, fontFeatureSettings = "tnum"),
            modifier = Modifier.alignByBaseline()
        )
        Text(text = unit, modifier = Modifier.alignByBaseline().padding(start = 4.dp))
    }
}
