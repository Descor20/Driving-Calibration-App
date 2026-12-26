package com.example.calibration_app.trip

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.calibration_app.R

@Composable
fun DeleteDialog(close: () -> Unit, confirm: () -> Unit) {
    AlertDialog(
        onDismissRequest = { close() },
        title = { Text(stringResource(R.string.delete_trip)) },
        text = { Text(stringResource(R.string.delete_warning)) },
        confirmButton = {
            TextButton(onClick = { confirm() }) {
                Text(stringResource(R.string.delete_confirm), color = MaterialTheme.colorScheme.error)
            }
        },
        dismissButton = {
            TextButton(onClick = { close() }) { Text(stringResource(R.string.cancel)) }
        }
    )
}
