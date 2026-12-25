package com.example.calibration_app.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.calibration_app.R
import com.example.calibration_app.ui.components.AppLogo
import com.example.calibration_app.profile.ProfileButton

@Composable
fun HomeHeader(memberSince: Long, settings: () -> Unit, logout: () -> Unit) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            AppLogo()
            ProfileButton(memberSince, settings, logout)
        }
        Text(text = stringResource(R.string.hello), fontSize = 32.sp, fontWeight = FontWeight.Light)
        Text(text = stringResource(R.string.home_title), fontSize = 32.sp, fontWeight = FontWeight.ExtraBold)
        Text(text = stringResource(R.string.home_subtitle), fontSize = 18.sp)
    }
}
