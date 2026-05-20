package com.apnasarthi.app.service.presentation.screens

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.apnasarthi.app.service.R
import com.apnasarthi.app.service.presentation.navigation.Screen
import com.apnasarthi.app.service.ui.theme.firstGreen
import com.apnasarthi.app.service.ui.theme.fourthGreen
import com.apnasarthi.app.service.ui.theme.gold
import com.apnasarthi.app.service.ui.theme.secondGreen
import com.apnasarthi.app.service.ui.theme.softWhite
import com.apnasarthi.app.service.ui.theme.thirdGreen
import kotlinx.coroutines.delay

// SAFE WAY TO GET ACTIVITY
fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Composable
fun SplashScreen(navController: NavController) {

    val activity = LocalContext.current.findActivity()

    // HIDE STATUS BAR
    DisposableEffect(Unit) {

        val window = activity?.window
        val decorView = window?.decorView

        if (window != null && decorView != null) {

            val controller = WindowInsetsControllerCompat(window, decorView)

            // Hide ONLY in splash
            controller.hide(WindowInsetsCompat.Type.statusBars())

            controller.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        }

        onDispose {

            // VERY IMPORTANT
            if (window != null && decorView != null) {

                val controller = WindowInsetsControllerCompat(window, decorView)

                // SHOW AGAIN after splash closes
                controller.show(WindowInsetsCompat.Type.statusBars())
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "")

    // LOADING ANIMATION
    val loading by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400),
            repeatMode = RepeatMode.Restart
        ),
        label = ""
    )

    // GLOW ANIMATION
    val glowAlpha by infiniteTransition.animateFloat(
        initialValue = 0.15f,
        targetValue = 0.30f,
        animationSpec = infiniteRepeatable(
            animation = tween(1800),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    // BREATHING SCALE
    val breathing by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 2200,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    // ROTATION
    val rotation by infiniteTransition.animateFloat(
        initialValue = -2f,
        targetValue = 2f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 3500,
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = ""
    )

    LaunchedEffect(Unit) {

        delay(2500)

//        navController.navigate(Screen.Login.route) {
//            popUpTo(0) { inclusive = true }
//            launchSingleTop = true
//        }

        navController.navigate(Screen.Login.route) {
            popUpTo(navController.graph.startDestinationId) {
                inclusive = true
            }
        }
    }

    // UI
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        firstGreen,
                        secondGreen,
                        thirdGreen,
                        fourthGreen
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(1200f, 1200f)
                )
            )
    ) {

        // TOP LIGHT EFFECT
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(280.dp)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.05f),
                            Color.Transparent
                        )
                    )
                )
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.weight(1f))

            // LOGO SECTION
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(210.dp)
            ) {

                // GLOW
                Box(
                    modifier = Modifier
                        .size(170.dp)
                        .alpha(glowAlpha)
                        .background(
                            brush = Brush.radialGradient(
                                colors = listOf(
                                    gold,
                                    Color.Transparent
                                )
                            ),
                            shape = CircleShape
                        )
                        .blur(55.dp)
                )

                // GLASS BACKGROUND
                Box(
                    modifier = Modifier
                        .size(165.dp)
                        .background(
                            color = Color.White.copy(alpha = 0.1f),
                            shape = CircleShape
                        )
                )

                // BORDER
                Box(
                    modifier = Modifier
                        .size(165.dp)
                        .border(
                            width = 1.dp,
                            color = Color.Green.copy(alpha = 0.15f),
                            shape = CircleShape
                        )
                )

                // LOGO
                Image(
                    painter = painterResource(
                        id = R.drawable.apna_logo
                    ),
                    contentDescription = null,
                    modifier = Modifier
                        .size(120.dp)
                        .graphicsLayer {
                            scaleX = breathing
                            scaleY = breathing
                            rotationZ = rotation
                        },
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // APP NAME
            Text(
                text = "Apna Sharthi",
                color = softWhite,
                fontSize = 34.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            // TAGLINE
            Text(
                text = "Apno Ka Saathi, Har Kadam Sath",
                color = Color.White.copy(alpha = 0.72f),
                fontSize = 14.sp,
                letterSpacing = 0.4.sp
            )

            Spacer(modifier = Modifier.height(70.dp))

            // LOADER
            Box(
                modifier = Modifier
                    .width(140.dp)
                    .height(4.dp)
                    .background(
                        Color.White.copy(alpha = 0.10f),
                        shape = RoundedCornerShape(50.dp)
                    )
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .width(45.dp)
                        .offset(x = ((loading * 95).dp))
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(
                                    Color.Transparent,
                                    gold,
                                    Color.White,
                                    gold,
                                    Color.Transparent
                                )
                            ),
                            shape = RoundedCornerShape(50.dp)
                        )
                )
            }

            Spacer(modifier = Modifier.weight(1f))

            // FOOTER
            Text(
                text = "Powered by Apna Sharthi",
                color = Color.White.copy(alpha = 0.50f),
                fontSize = 12.sp,
                modifier = Modifier.padding(bottom = 28.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {

    SplashScreen(
        navController = rememberNavController()
    )
}