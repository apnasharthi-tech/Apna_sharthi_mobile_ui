package com.example.apnasarthi

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.apnasarthi.presentation.navigation.AppNavGraph
import com.example.apnasarthi.ui.theme.ApnaSarthiTheme

class MainActivity : AppCompatActivity() {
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