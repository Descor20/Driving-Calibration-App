package com.example.calibration_app.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.calibration_app.R
import com.example.calibration_app.analysis.ScoreBand

/* The score with its band, never the color alone */
@Composable
fun ScoreLabel(score: Int) {
    val (label, color) = when (ScoreBand.of(score)) {
        ScoreBand.SMOOTH -> R.string.band_smooth to Color(0xFF3E8E41)
        ScoreBand.ATTENTIVE -> R.string.band_attentive to Color(0xFFC46A00)
        ScoreBand.HARSH -> R.string.band_harsh to Color(0xFFD0342C)
    }
    Text(text = "$score/100  ·  " + stringResource(label), color = color, fontWeight = FontWeight.ExtraBold)
}
