package com.apnasarthi.app.service.presentation.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.apnasarthi.app.service.R

@Composable
fun LoginHeader(welcomeText: String, welcomeFooterText: String) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 64.dp, start = 24.dp, end = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(R.drawable.apna_sharthi_logo),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth(0.65f)
                .height(140.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = welcomeText,
            fontSize = 24.sp,
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = welcomeFooterText,
            fontSize = 14.sp,
            color = Color.Gray
        )
    }
}