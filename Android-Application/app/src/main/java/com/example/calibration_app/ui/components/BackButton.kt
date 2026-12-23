package com.example.calibration_app.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/* The "<" button of every page: always on the top left, before the title */
@Composable
fun BackButton(back: () -> Unit) {
    RoundButton(back) {
        Text(text = "<", fontSize = 24.sp, fontWeight = FontWeight.Bold)
    }
}
