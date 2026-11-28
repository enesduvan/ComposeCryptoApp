package com.enesduvan.composecryptoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.enesduvan.composecryptoapp.screen.DetailsScreen
import com.enesduvan.composecryptoapp.screen.HomeScreen
import com.enesduvan.composecryptoapp.ui.theme.ComposeCryptoAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeCryptoAppTheme {
                val navController = rememberNavController()
                NavHost(navController=navController,startDestination= "HomeScreen"){
                    composable ("HomeScreen") {
                        HomeScreen(navController)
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
                        val CryptoId = remember { it.arguments?.getString("CryptoId")?:"1" }
                        val CryptoPrice = remember { it.arguments?.getString("CryptoPrice")?:"1"  }
                        DetailsScreen(CryptoId,CryptoPrice,navController)
                    }
                }
            }
        }
    }
}