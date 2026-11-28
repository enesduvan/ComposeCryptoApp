package com.enesduvan.composecryptoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.enesduvan.composecryptoapp.screen.DetailsScreen
import com.enesduvan.composecryptoapp.screen.HomeScreen
import com.enesduvan.composecryptoapp.ui.theme.ComposeCryptoAppTheme
import dagger.hilt.android.AndroidEntryPoint

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeCryptoAppTheme {
                val navController = rememberNavController()
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xFF0B1020))
                ) {
                    NavHost(navController=navController,startDestination= "HomeScreen"){
                        composable ("HomeScreen") {
                            HomeScreen(navController, viewModel())
                        }
                        composable ("DetailsScreen/{CryptoId}/{CryptoPrice}", arguments = listOf(
                            navArgument("CryptoId") {
                                type = NavType.StringType
                                defaultValue = "1"
                            },
                            navArgument("CryptoPrice") {
                                type = NavType.StringType
                                defaultValue = "1"
                            }
                        )) {
                            val CryptoId = it.arguments?.getString("CryptoId") ?: "1"
                            val CryptoPrice = it.arguments?.getString("CryptoPrice") ?: "1"
                            DetailsScreen(CryptoId, CryptoPrice, navController,viewModel())
                        }
                    }
                }
            }
        }
    }
}