package com.example.healthconnect.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ChildFriendly
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Healing
import androidx.compose.material.icons.filled.MedicalServices
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

data class Specialty(
    val id: String,
    val name: String,
    val icon: ImageVector,
    val backgroundColor: Color,
    val iconColor: Color
)

val specialties = listOf(
    Specialty("cardiology", "Cardiology", Icons.Default.Favorite, Color(0xFFFEE2E2), Color(0xFFDC2626)),
    Specialty("neurology", "Neurology", Icons.Default.Psychology, Color(0xFFF3E8FF), Color(0xFF9333EA)),
    Specialty("pediatrics", "Pediatrics", Icons.Default.ChildFriendly, Color(0xFFFCE7F3), Color(0xFFDB2777)),
    Specialty("general", "General", Icons.Default.MedicalServices, Color(0xFFDBEAFE), Color(0xFF2563EB)),
    Specialty("ophthalmology", "Eye Care", Icons.Default.Visibility, Color(0xFFD1FAE5), Color(0xFF059669)),
    Specialty("orthopedics", "Orthopedics", Icons.Default.Healing, Color(0xFFFFF7ED), Color(0xFFF97316))
)
