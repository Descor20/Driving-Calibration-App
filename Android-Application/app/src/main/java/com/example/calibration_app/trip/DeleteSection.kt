package com.example.calibration_app.trip

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.calibration_app.R

/* At the bottom of the trip page. Asks before deleting. */
@Composable
fun DeleteSection(delete: () -> Unit) {
    var asking by rememberSaveable { mutableStateOf(false) }

    OutlinedButton(onClick = { asking = true }, modifier = Modifier.fillMaxWidth()) {
        Text(text = stringResource(R.string.delete_trip), color = MaterialTheme.colorScheme.error)
    }
    if (asking) {
        DeleteDialog({ asking = false }) {
            asking = false
            delete()
        }
    }
}
