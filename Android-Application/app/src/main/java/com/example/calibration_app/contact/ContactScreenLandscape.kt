package com.example.calibration_app.contact

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ContactScreenLandscape(status: SendStatus, send: (String, String) -> Unit, back: () -> Unit) {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .imePadding()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ContactHeader(back)
            Spacer(modifier = Modifier.height(16.dp))
            ContactForm(status, send, 3, Modifier.fillMaxWidth(0.7f).verticalScroll(rememberScrollState()))
        }
    }
}
