package com.example.calibration_app.profile

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.calibration_app.R
import com.example.calibration_app.reset.ResetDialog
import com.example.calibration_app.ui.components.RoundButton

/* Round avatar which opens the account menu */
@Composable
fun ProfileButton(memberSince: Long, settings: () -> Unit, logout: () -> Unit) {
    var open by remember { mutableStateOf(false) }
    var asking by remember { mutableStateOf(false) }

    Box {
        RoundButton({ open = true }) {
            Icon(
                painter = painterResource(R.drawable.ic_user),
                contentDescription = stringResource(R.string.my_account),
                modifier = Modifier.size(30.dp)
            )
        }
        ProfileMenu(
            open,
            memberSince,
            { open = false },
            { open = false; settings() },
            { open = false; asking = true },
            { open = false; logout() }
        )
        if (asking) ResetDialog { asking = false }
    }
}
