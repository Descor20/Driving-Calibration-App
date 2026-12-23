package com.example.calibration_app.home

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.calibration_app.ui.theme.DarkBrown
import com.example.calibration_app.ui.theme.WarmMist

@Composable
fun NavItem(icon: Int, label: Int, selected: Boolean, action: () -> Unit) {
    FilledIconButton(
        onClick = { action() },
        modifier = Modifier.size(48.dp),
        shape = CircleShape,
        colors = IconButtonDefaults.filledIconButtonColors(
            containerColor = if (selected) DarkBrown else WarmMist,
            contentColor = if (selected) Color.White else DarkBrown
        )
    ) {
        Icon(painterResource(icon), contentDescription = stringResource(label))
    }
}
