package com.apnasarthi.app.service

import android.content.Context
import android.os.Bundle
import android.util.Log
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.apnasarthi.app.service.presentation.navigation.AppNavGraph
import com.apnasarthi.app.service.presentation.screens.DashBoardScreen
import com.apnasarthi.app.service.ui.theme.ApnaSarthiTheme

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            ApnaSarthiTheme {
                val navController = rememberNavController()

                AppNavGraph(navController = navController)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashBoardScreenPreview() {
    ApnaSarthiTheme {
        AppNavGraph(
            navController = rememberNavController()
        )
    }
}