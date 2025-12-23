package com.example.healthconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.healthconnect.ui.Auth.LoginScreen
import com.example.healthconnect.ui.Auth.SignupScreen
import com.example.healthconnect.ui.chat.MessageScreen
import com.example.healthconnect.ui.doctor.DoctorDetailsScreen
import com.example.healthconnect.ui.doctor.sampleDoctor
import com.example.healthconnect.ui.home.DashboardScreen
import com.example.healthconnect.ui.home.HomeScreen
import com.example.healthconnect.ui.map.MapScreen
import com.example.healthconnect.ui.profile.ProfileScreen
import com.example.healthconnect.ui.results.ResultsScreen
import com.example.healthconnect.ui.schedule.ConfirmationScreen
import com.example.healthconnect.ui.schedule.ScheduleScreen
import org.osmdroid.config.Configuration

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().load(applicationContext, getSharedPreferences(packageName, MODE_PRIVATE))
        setContent {
            HealthConnectApp()
        }
    }
}

@Composable
fun HealthConnectApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLogin = { navController.navigate("dashboard") },
                onSignup = { navController.navigate("signup") }
            )
        }
        composable("signup") {
            SignupScreen(
                onSignup = { navController.navigate("dashboard") },
                onLogin = { navController.navigate("login") }
            )
        }
        composable("dashboard") {
            DashboardScreen(
                onNavigateToProfile = { navController.navigate("profile") },
                onNavigateToHome = { navController.navigate("home") },
                onNavigateToSchedule = { navController.navigate("schedule") },
                onNavigateToMap = { navController.navigate("map") }
            )
        }
        composable("home") {
            HomeScreen(
                onSearch = { query, specialty ->
                    navController.navigate("results?query=$query&specialty=$specialty")
                },
                onBack = { navController.popBackStack() }
            )
        }
        composable(
            "results?query={query}&specialty={specialty}",
            arguments = listOf(
                navArgument("query") { nullable = true },
                navArgument("specialty") { nullable = true })
        ) { backStackEntry ->
            ResultsScreen(
                searchQuery = backStackEntry.arguments?.getString("query"),
                specialty = backStackEntry.arguments?.getString("specialty"),
                onSelectDoctor = { navController.navigate("doctorDetails") },
                onBack = { navController.popBackStack() }
            )
        }
        composable("doctorDetails") {
            DoctorDetailsScreen(
                doctor = sampleDoctor,
                onBack = { navController.popBackStack() },
                onMessage = { navController.navigate("message") },
                onCall = { /* TODO: Handle call */ }
            )
        }
        composable("profile") {
            ProfileScreen(
                onBack = { navController.popBackStack() },
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable("schedule") {
            ScheduleScreen(
                onBack = { navController.popBackStack() },
                onConfirm = { navController.navigate("confirmation") }
            )
        }
        composable("message") {
            MessageScreen(
                onBack = { navController.popBackStack() }
            )
        }
        composable("map") {
            MapScreen(
                onBack = { navController.popBackStack() },
                onSelectDoctor = { navController.navigate("doctorDetails") }
            )
        }
        composable("confirmation") {
            ConfirmationScreen(
                onBackToDashboard = {
                    navController.navigate("dashboard") {
                        popUpTo("dashboard") { inclusive = false }
                    }
                },
                onAddToCalendar = { /* TODO: Handle Add to Calendar */ }
            )
        }
    }
}
