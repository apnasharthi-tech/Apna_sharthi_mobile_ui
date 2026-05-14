package com.example.apnasarthi.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.apnasarthi.presentation.components.LoginBottomSection
import com.example.apnasarthi.presentation.components.LoginHeader
import com.example.apnasarthi.presentation.navigation.Screen
import com.example.apnasarthi.ui.theme.lightAppBg
import kotlinx.coroutines.delay

@Composable
fun OtpScreen(navController: NavController) {

    val otpLength = 6
    val otpValues = remember { mutableStateListOf("", "", "", "", "", "") }
    val focusRequesters = List(otpLength) { FocusRequester() }

    val otp = otpValues.joinToString("")

    var timer by remember { mutableStateOf(30) }

    // 🔥 Timer
    LaunchedEffect(Unit) {
        while (timer > 0) {
            delay(1000)
            timer--
        }
    }

    // Auto focus first box
    LaunchedEffect(Unit) {
        focusRequesters[0].requestFocus()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(lightAppBg)
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .imePadding()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding() // smooth keyboard push
        ) {

            // TOP SECTION
            LoginHeader(
                "OTP Verification",
                "Enter the 6-digit code sent to your number"
            )

            Spacer(modifier = Modifier.height(30.dp))

            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {

                // OTP BOXES
                Row(
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    otpValues.forEachIndexed { index, value ->
                        BasicTextField(
                            value = value,
                            onValueChange = { newValue ->
                                if (newValue.length <= 1) {
                                    otpValues[index] = newValue
                                    if (newValue.isNotEmpty() && index < otpLength - 1) {
                                        focusRequesters[index + 1].requestFocus()
                                    }
                                }

                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                fontSize = 20.sp,
                                textAlign = TextAlign.Center,
                                color = Color.Black
                            ),
                            modifier = Modifier
                                .size(50.dp)
                                .background(Color.LightGray, RoundedCornerShape(10.dp))
                                .focusRequester(focusRequesters[index])
                                .wrapContentHeight(Alignment.CenterVertically)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                // RESEND TIMER
                androidx.compose.material3.Text(
                    text = if (timer > 0)
                        "Resend OTP in 00:$timer"
                    else
                        "Resend OTP",
                    color = if (timer > 0) Color.Gray else Color(0xFF1B5E20)
                )

                Spacer(modifier = Modifier.height(30.dp))

                // Footer
                LoginBottomSection(
                    "Varify OTP",
                    enabled = otp.length == 6,
                    onContinue = {
                        if (otp.length == 6) {
                            navController.navigate(Screen.Otp.route)
                        }
                    }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OtpScreenPreview() {
    OtpScreen(
        navController = rememberNavController()
    )
}