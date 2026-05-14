package com.example.shalenammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.shalenammapride.ui.screens.*
import com.example.shalenammapride.ui.theme.ShaleNammaPrideTheme

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import java.util.Date

class MainActivity : ComponentActivity() {
    private val auth = FirebaseAuth.getInstance()
    private val database = FirebaseDatabase.getInstance().reference

    private fun logEvent(eventType: String) {
        val user = auth.currentUser
        if (user != null) {
            val logEntry = mapOf(
                "userId" to user.uid,
                "email" to user.email,
                "timestamp" to Date().toString(),
                "event" to eventType
            )
            database.child("user_logs").push().setValue(logEntry)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var isKannada by remember { mutableStateOf(false) }
            
            ShaleNammaPrideTheme {
                val navController = rememberNavController()
                
                // Stable lambdas to prevent unnecessary NavHost recompositions
                val onLanguageToggle = remember { { isKannada = !isKannada } }
                val onLogout: () -> Unit = remember(navController) {
                    {
                        logEvent("LOGOUT")
                        auth.signOut()
                        navController.navigate("login") {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                }
                val onNavigate: (String) -> Unit = remember(navController) {
                    { route ->
                        if (navController.currentBackStackEntry?.destination?.route != route) {
                            navController.navigate(route) {
                                // Avoid building up a large stack of destinations
                                popUpTo("dashboard") { saveState = true }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                }

                NavHost(navController = navController, startDestination = if (auth.currentUser != null) "dashboard" else "login") {
                    composable("login") {
                        LoginScreen(onLoginSuccess = {
                            logEvent("LOGIN")
                            navController.navigate("dashboard") {
                                popUpTo("login") { inclusive = true }
                            }
                        })
                    }
                    composable("dashboard") {
                        DashboardScreen(
                            isKannada = isKannada,
                            onLanguageToggle = onLanguageToggle,
                            onLogout = onLogout,
                            onNavigate = onNavigate
                        )
                    }
                    composable("daily_meal") {
                        DailyMealScreen(
                            isKannada = isKannada,
                            onLanguageToggle = onLanguageToggle,
                            onLogout = onLogout,
                            onNavigate = onNavigate,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("facility_tour") {
                        FacilityTourScreen(
                            isKannada = isKannada,
                            onLanguageToggle = onLanguageToggle,
                            onLogout = onLogout,
                            onNavigate = onNavigate,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("student_stars") {
                        StudentStarsScreen(
                            isKannada = isKannada,
                            onLanguageToggle = onLanguageToggle,
                            onLogout = onLogout,
                            onNavigate = onNavigate,
                            onBack = { navController.popBackStack() }
                        )
                    }
                    composable("feedback") {
                        FeedbackScreen(
                            isKannada = isKannada,
                            onLanguageToggle = onLanguageToggle,
                            onLogout = onLogout,
                            onNavigate = onNavigate,
                            onBack = { navController.popBackStack() }
                        )
                    }
                }
            }
        }
    }
}
