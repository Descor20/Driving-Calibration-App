package com.example.calibration_app.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.calibration_app.ui.theme.DarkBrown

@Composable
fun RoundButton(action: () -> Unit, content: @Composable () -> Unit) {
    FilledIconButton(
        onClick = { action() },
        modifier = Modifier.size(52.dp),
        shape = CircleShape,
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = DarkBrown,
            contentColor = Color.White
        )
    ) {
        content()
    }
}
