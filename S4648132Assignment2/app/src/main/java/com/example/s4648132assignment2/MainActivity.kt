package com.example.s4648132assignment2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.s4648132assignment2.data.Entity
import com.example.s4648132assignment2.ui.screens.DashboardScreen
import com.example.s4648132assignment2.ui.screens.DetailsScreen
import com.example.s4648132assignment2.ui.screens.LoginScreen
import com.example.s4648132assignment2.ui.theme.S4648132Assignment2Theme
import dagger.hilt.android.AndroidEntryPoint // --- IMPORT THIS ---

// --- ADD THIS ANNOTATION ---
@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            S4648132Assignment2Theme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = { keypass ->
                    // On successful login, navigate to the dashboard with the keypass
                    navController.navigate("dashboard/$keypass")
                }
            )
        }

        composable(
            route = "dashboard/{keypass}",
            arguments = listOf(navArgument("keypass") { type = NavType.StringType })
        ) { backStackEntry ->
            val keypass = backStackEntry.arguments?.getString("keypass") ?: ""
            DashboardScreen(
                keypass = keypass,
                onEntityClick = { entity ->
                    navController.currentBackStackEntry?.savedStateHandle?.set("entity", entity)
                    navController.navigate("details")
                }
            )
        }

        composable("details") {
            val entity = navController.previousBackStackEntry?.savedStateHandle?.get<Entity>("entity")
            if (entity != null) {
                DetailsScreen(entity = entity)
            }
        }
    }
}
