package com.example.healthconnect

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.healthconnect.data.auth.LoginViewModel
import com.example.healthconnect.data.auth.SignupViewModel
import com.example.healthconnect.ui.Auth.LoginScreen
import com.example.healthconnect.ui.Auth.SignupScreen
import com.example.healthconnect.ui.admin.AddDoctorScreen
import com.example.healthconnect.ui.admin.AdminDashboardScreen
import com.example.healthconnect.ui.admin.UserListScreen
import com.example.healthconnect.ui.chat.MessageScreen
import com.example.healthconnect.ui.doctor.AvailabilityScreen
import com.example.healthconnect.ui.doctor.DoctorDashboardScreen
import com.example.healthconnect.ui.doctor.DoctorDetailsScreen
import com.example.healthconnect.ui.doctor.sampleDoctor
import com.example.healthconnect.ui.home.DashboardScreen
import com.example.healthconnect.ui.home.HomeScreen
import com.example.healthconnect.ui.map.MapScreen
import com.example.healthconnect.ui.profile.ProfileScreen
import com.example.healthconnect.ui.results.ResultsScreen
import com.example.healthconnect.ui.schedule.ConfirmationScreen
import com.example.healthconnect.ui.schedule.ScheduleScreen
import com.example.healthconnect.ui.theme.HealthConnectTheme
import org.osmdroid.config.Configuration

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().load(applicationContext, getSharedPreferences(packageName, MODE_PRIVATE))
        setContent {
            HealthConnectTheme {
                HealthConnectApp()
            }
        }
    }
}

@Composable
fun HealthConnectApp() {
    val navController = rememberNavController()
    val signupViewModel: SignupViewModel = viewModel()
    val loginViewModel: LoginViewModel = viewModel()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onAdminLogin = {
                    navController.navigate("admin_dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onPatientLogin = {
                    navController.navigate("dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onDoctorLogin = {
                    navController.navigate("doctor_dashboard") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onSignupClick = { navController.navigate("signup") },
                loginViewModel = loginViewModel,
                signupViewModel = signupViewModel
            )
        }
        composable("signup") {
            SignupScreen(
                onSignupSuccess = { 
                    navController.navigate("login") {
                        popUpTo("signup") { inclusive = true }
                    }
                },
                onLoginClick = { navController.popBackStack() },
                signupViewModel = signupViewModel
            )
        }
        composable("admin_dashboard") {
            AdminDashboardScreen(
                onAddDoctorClick = { navController.navigate("add_doctor") },
                onManageDoctorsClick = { navController.navigate("user_list/doctor") },
                onManagePatientsClick = { navController.navigate("user_list/patient") }
            )
        }
        composable("user_list/{role}") { backStackEntry ->
            UserListScreen(
                role = backStackEntry.arguments?.getString("role") ?: "",
                onBack = { navController.popBackStack() }
            )
        }
        composable("add_doctor") {
            AddDoctorScreen(
                onDoctorAdded = { navController.popBackStack() },
                onBack = { navController.popBackStack() },
                signupViewModel = signupViewModel
            )
        }
        composable("doctor_dashboard") {
            DoctorDashboardScreen(
                onManageProfile = { navController.navigate("profile") },
                onManageAvailability = { navController.navigate("availability") }
            )
        }
        composable("availability") {
            AvailabilityScreen(onBack = { navController.popBackStack() })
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