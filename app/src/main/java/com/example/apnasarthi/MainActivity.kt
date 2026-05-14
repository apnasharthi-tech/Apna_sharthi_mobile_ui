package com.example.apnasarthi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.apnasarthi.presentation.components.NetworkDialog
import com.example.apnasarthi.presentation.navigation.AppNavGraph
import com.example.apnasarthi.presentation.navigation.Screen
import com.example.apnasarthi.presentation.screens.DashBoardScreen
import com.example.apnasarthi.ui.theme.ApnaSarthiTheme
import com.example.apnasarthi.utils.NetworkMonitor

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApnaSarthiTheme {
                AppNavGraph(
                    navController = rememberNavController()
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ApnaSarthiTheme {
        val navController = rememberNavController()

        AppNavGraph(navController = navController)
    }
}