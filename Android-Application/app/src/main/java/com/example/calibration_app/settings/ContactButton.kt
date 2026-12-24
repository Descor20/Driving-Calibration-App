package com.example.calibration_app.settings

import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.stringResource
import com.example.calibration_app.R

/* Discreet button at the bottom of the settings */
@Composable
fun ContactButton(contact: () -> Unit, modifier: Modifier = Modifier) {
    OutlinedButton(onClick = { contact() }, modifier = modifier.alpha(0.6f)) {
        Text(text = stringResource(R.string.contact), color = MaterialTheme.colorScheme.onBackground)
    }
}
