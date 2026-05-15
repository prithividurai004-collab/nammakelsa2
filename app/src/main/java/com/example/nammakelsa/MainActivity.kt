package com.example.nammakelsa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import com.example.nammakelsa.navigation.AppNavigation
import com.example.nammakelsa.ui.theme.NammaKelsaTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NammaKelsaTheme {
                val navController = rememberNavController()
                Surface {
                    AppNavigation(navController = navController)
                }
            }
        }
    }
}
