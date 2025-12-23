package com.example.healthconnect.ui.doctor

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Chat
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.healthconnect.R

data class Doctor(
    val id: String,
    val name: String,
    val specialty: String,
    val photoResId: Int, // Using a drawable resource for the photo
    val rating: Double,
    val reviews: Int,
    val bio: String,
    val phone: String,
    val location: String,
    val distance: String,
    val hours: String
)

// Dummy data for preview
val sampleDoctor = Doctor(
    id = "1",
    name = "Dr. Sarah Johnson",
    specialty = "Cardiologist",
    photoResId = R.drawable.doctor_photo, // Replace with your actual drawable
    rating = 4.9,
    reviews = 248,
    bio = "Dr. Sarah Johnson is a highly-rated cardiologist with over 15 years of experience. She is dedicated to providing the best care for her patients and is passionate about heart health.",
    phone = "+1 123 456 7890",
    location = "123 Medical Plaza, Suite 100",
    distance = "1.2km",
    hours = "8:00 AM - 5:00 PM"
)

@Composable
fun DoctorDetailsScreen(
    doctor: Doctor,
    onBack: () -> Unit,
    onMessage: () -> Unit,
    onCall: () -> Unit
) {
    val scrollState = rememberScrollState()
    
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFF9FAFB))) {
        Column(modifier = Modifier.verticalScroll(scrollState)) {
            // Header Image
            Box(modifier = Modifier.height(288.dp)) {
                Image(
                    painter = painterResource(id = doctor.photoResId),
                    contentDescription = doctor.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            
            // Content
            Column(modifier = Modifier.padding(24.dp)) {
                 // Main Info Card
                MainInfoCard(doctor = doctor)
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Contact Info
                ContactInfoCard(doctor = doctor)

                Spacer(modifier = Modifier.height(16.dp))
                
                // Map Placeholder
                MapCard(location = doctor.location)
            }

            Spacer(modifier = Modifier.height(100.dp)) // Space for the floating action buttons
        }

        // Back Button
        IconButton(
            onClick = onBack, 
            modifier = Modifier.padding(start = 24.dp, top = 48.dp).size(48.dp),
            colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White.copy(alpha = 0.9f))
        ) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
        }

        // Action Buttons at the bottom
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .align(Alignment.BottomCenter),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(
                onClick = onMessage,
                modifier = Modifier.weight(1f).height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color(0xFF3B82F6)),
                elevation = ButtonDefaults.buttonElevation(4.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.Chat, contentDescription = "Message")
                Spacer(modifier = Modifier.width(8.dp))
                Text("Message", fontWeight = FontWeight.Bold)
            }
            Button(
                onClick = onCall,
                modifier = Modifier.weight(1f).height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = Color.White),
                contentPadding = PaddingValues(),
                elevation = ButtonDefaults.buttonElevation(4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color(0xFF22C55E), Color(0xFF14B8A6))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Phone, contentDescription = "Call")
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Call", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun MainInfoCard(doctor: Doctor) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(doctor.name, fontWeight = FontWeight.Bold, fontSize = 22.sp, color = Color(0xFF1F2937))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(doctor.specialty, color = Color(0xFF3B82F6), fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Star, contentDescription = "Rating", tint = Color(0xFFFBBF24), modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("${doctor.rating}", fontWeight = FontWeight.Bold, color = Color(0xFF374151))
                        Text(" (${doctor.reviews} reviews)", color = Color(0xFF6B7280), fontSize = 14.sp)
                    }
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.background(Color(0xFFEFF6FF), RoundedCornerShape(16.dp)).padding(8.dp)) {
                    Icon(Icons.Default.VerifiedUser, contentDescription = "Verified", tint = Color(0xFF3B82F6), modifier = Modifier.size(24.dp))
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("Verified", color = Color(0xFF3B82F6), fontSize = 12.sp)
                }
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color(0xFFF3F4F6))
            Text("About", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
            Spacer(modifier = Modifier.height(8.dp))
            Text(doctor.bio, color = Color(0xFF4B5563), fontSize = 14.sp, lineHeight = 22.sp)
        }
    }
}

@Composable
private fun ContactInfoCard(doctor: Doctor) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Contact Information", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
            Spacer(modifier = Modifier.height(16.dp))
            ContactRow(icon = Icons.Default.Phone, label = "Phone", value = doctor.phone, iconBgColor = Color(0xFFEFF6FF), iconColor = Color(0xFF3B82F6))
            Spacer(modifier = Modifier.height(16.dp))
            ContactRow(icon = Icons.Default.LocationOn, label = "Address", value = doctor.location, iconBgColor = Color(0xFFF0FDF4), iconColor = Color(0xFF22C55E))
            Spacer(modifier = Modifier.height(16.dp))
            ContactRow(icon = Icons.Default.Schedule, label = "Working Hours", value = doctor.hours, iconBgColor = Color(0xFFF5F3FF), iconColor = Color(0xFF8B5CF6))
        }
    }
}

@Composable
private fun ContactRow(icon: ImageVector, label: String, value: String, iconBgColor: Color, iconColor: Color) {
    Row(verticalAlignment = Alignment.Top) {
        Box(modifier = Modifier.size(48.dp).background(iconBgColor, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = label, tint = iconColor, modifier = Modifier.size(24.dp))
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(label, color = Color(0xFF6B7280), fontSize = 14.sp)
            Text(value, color = Color(0xFF1F2937), fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
        }
    }
}

@Composable
private fun MapCard(location: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 8.dp
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("Location", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
            Spacer(modifier = Modifier.height(16.dp))
            Box(modifier = Modifier.fillMaxWidth().height(192.dp).background(Brush.verticalGradient(listOf(Color(0xFFEFF6FF), Color(0xFFF0FDF4))), RoundedCornerShape(16.dp)), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Default.LocationOn, contentDescription = "Map view", tint = Color(0xFF3B82F6), modifier = Modifier.size(48.dp))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text("Map View", color = Color(0xFF374151), fontWeight = FontWeight.SemiBold)
                    Text(location, color = Color(0xFF6B7280), fontSize = 12.sp, modifier = Modifier.padding(horizontal = 16.dp))
                }
            }
        }
    }
}

// Note: You will need to add a placeholder image named 'doctor_photo.png' to your
// `app/src/main/res/drawable` folder for the preview to work.
