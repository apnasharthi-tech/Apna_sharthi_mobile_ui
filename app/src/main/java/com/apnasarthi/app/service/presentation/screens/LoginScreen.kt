package com.apnasarthi.app.service.presentation.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.apnasarthi.app.service.presentation.components.LoginBottomSection
import com.apnasarthi.app.service.presentation.components.LoginHeader
import com.apnasarthi.app.service.presentation.components.NetworkDialog
import com.apnasarthi.app.service.presentation.components.PhoneInputCard
import com.apnasarthi.app.service.presentation.components.SkipSection
import com.apnasarthi.app.service.presentation.navigation.Screen
import com.apnasarthi.app.service.ui.theme.lightAppBg
import com.apnasarthi.app.service.utils.NetworkMonitor
import com.apnasarthi.app.service.R

@Composable
fun LoginScreen(navController: NavController) {

    var phone by remember { mutableStateOf("") }

    val context = LocalContext.current
    val networkMonitor = remember { NetworkMonitor(context) }
    val isConnected by networkMonitor.isConnected.collectAsState()

    //NETWORK DIALOG
    if (!isConnected) {
        NetworkDialog(
            onRetry = {
                // manual refresh
                networkMonitor.checkNow()
            }
        )
    }

    val isPhoneValid =
        phone.length == 10 &&
                phone.all { it.isDigit() }

    // SCREEN FADE ANIMATION
    var startAnimation by remember {
        mutableStateOf(false)
    }

    val alphaAnimation by animateFloatAsState(
        targetValue = if (startAnimation) 1f else 0f,
        animationSpec = tween(900),
        label = ""
    )

    LaunchedEffect(Unit) {
        startAnimation = true
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        lightAppBg,
                        Color(0xFFF4F7F5),
                        Color(0xFFEFF5F1)
                    )
                )
            )
            .windowInsetsPadding(WindowInsets.safeDrawing)
            .imePadding()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .alpha(alphaAnimation)
        ) {

            // TOP SECTION
            LoginHeader(
                stringResource(R.string.welcome_text),
                stringResource(R.string.welcome_sub_text)
            )

            Spacer(modifier = Modifier.height(28.dp))

            // PHONE CARD
            PhoneInputCard(
                phone = phone,
                onPhoneChange = {
                    phone = it.filter { ch ->
                        ch.isDigit()
                    }
                }
            )

            // SKIP SECTION
            SkipSection(
                onSkip = {
                    navController.navigate(
                        Screen.Dashboard.route
                    ) {
                        popUpTo(0)

                        launchSingleTop = true
                    }
                }
            )

            Spacer(modifier = Modifier.weight(1f))

            // CONTINUE BUTTON
            LoginBottomSection(
                stringResource(R.string.continue_txt),
                enabled = isPhoneValid,
                onContinue = {

                    if (isPhoneValid) {

                        navController.navigate(Screen.Dashboard.route) {
                            popUpTo(0)
                            launchSingleTop = true
                        }
                    }
                }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen(
        navController = rememberNavController()
    )
}