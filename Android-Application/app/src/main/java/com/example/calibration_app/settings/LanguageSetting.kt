package com.example.calibration_app.settings

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R

/* Each language is written in its own language */
private val Languages = listOf("en" to "English", "fr" to "Français")

/* Label on the left, drop-down menu on the right */
@Composable
fun LanguageSetting(language: String, change: (String) -> Unit) {
    var open by remember { mutableStateOf(false) }
    val current = Languages.firstOrNull { it.first == language }?.second ?: "English"

    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(16.dp)) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.language),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            Box {
                OutlinedButton(onClick = { open = true }) {
                    Text(text = "$current  ▾")
                }
                DropdownMenu(expanded = open, onDismissRequest = { open = false }) {
                    for ((code, name) in Languages) {
                        DropdownMenuItem(
                            text = { Text(name) },
                            onClick = {
                                open = false
                                if (code != language) change(code)
                            }
                        )
                    }
                }
            }
        }
    }
}
