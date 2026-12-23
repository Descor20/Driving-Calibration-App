package com.example.calibration_app.home

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R

/* The main action of the page */
@Composable
fun StartTile(record: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = { record() }, modifier = modifier.height(130.dp), shape = RoundedCornerShape(24.dp)) {
        Text(text = stringResource(R.string.start), fontSize = 22.sp, fontWeight = FontWeight.Bold)
    }
}
