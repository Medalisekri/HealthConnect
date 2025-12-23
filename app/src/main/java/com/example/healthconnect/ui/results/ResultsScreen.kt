package com.example.healthconnect.ui.results

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.healthconnect.R
import com.example.healthconnect.ui.doctor.Doctor

val mockDoctors = listOf(
    Doctor(
        id = "1",
        name = "Dr. Sarah Johnson",
        specialty = "Cardiologist",
        distance = "1.2 km",
        hours = "9:00 AM - 5:00 PM",
        phone = "+1 (555) 123-4567",
        bio = "Board-certified cardiologist with 15 years of experience. Specialized in preventive cardiology and heart disease management.",
        location = "123 Medical Plaza, New York, NY",
        rating = 4.8,
        photoResId = R.drawable.doctor_photo, // Replace with actual drawable
        reviews = 248
    ),
    Doctor(
        id = "2",
        name = "Dr. Michael Chen",
        specialty = "Pediatrician",
        distance = "2.5 km",
        hours = "8:00 AM - 6:00 PM",
        phone = "+1 (555) 234-5678",
        bio = "Dedicated pediatrician passionate about child health and development. Experienced in treating infants, children, and adolescents.",
        location = "456 Children's Hospital, New York, NY",
        rating = 4.9,
        photoResId = R.drawable.doctor_photo, // Replace with actual drawable
        reviews = 192
    ),
    Doctor(
        id = "3",
        name = "Dr. Emily Rodriguez",
        specialty = "General Physician",
        distance = "0.8 km",
        hours = "10:00 AM - 7:00 PM",
        phone = "+1 (555) 345-6789",
        bio = "Family medicine specialist providing comprehensive healthcare for patients of all ages. Focus on preventive care and wellness.",
        location = "789 Health Center, New York, NY",
        rating = 4.7,
        photoResId = R.drawable.doctor_photo, // Replace with actual drawable
        reviews = 310
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultsScreen(
    searchQuery: String?,
    specialty: String?,
    onSelectDoctor: (Doctor) -> Unit,
    onBack: () -> Unit
) {
    val title = when {
        !specialty.isNullOrEmpty() -> "${specialty.replaceFirstChar { it.uppercase() }} Doctors"
        !searchQuery.isNullOrEmpty() -> "Results for \"$searchQuery\""
        else -> "Doctors Near You"
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text(text = title, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1F2937))
                        Text(text = "${mockDoctors.size} doctors found", fontSize = 14.sp, color = Color.Gray)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        },
        containerColor = Color(0xFFF9FAFB)
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(mockDoctors) {
                DoctorCard(doctor = it, onSelectDoctor = onSelectDoctor)
            }
        }
    }
}

@Composable
private fun DoctorCard(doctor: Doctor, onSelectDoctor: (Doctor) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 2.dp,
        onClick = { onSelectDoctor(doctor) }
    ) {
        Row(modifier = Modifier.padding(16.dp)) {
            Image(
                painter = painterResource(id = doctor.photoResId),
                contentDescription = doctor.name,
                modifier = Modifier
                    .size(96.dp)
                    .clip(RoundedCornerShape(16.dp)),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                    Column {
                        Text(doctor.name, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1F2937))
                        Text(doctor.specialty, fontSize = 14.sp, color = Color(0xFF3B82F6), fontWeight = FontWeight.SemiBold)
                    }
                    IconButton(onClick = { /* TODO: Call */ }, modifier = Modifier.size(36.dp), colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFFF0FDF4))) {
                        Icon(Icons.Default.Phone, contentDescription = "Call", tint = Color(0xFF22C55E), modifier = Modifier.size(20.dp))
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Star, contentDescription = "Rating", tint = Color(0xFFFBBF24), modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("${doctor.rating}", fontWeight = FontWeight.Bold, color = Color(0xFF4B5563), fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(8.dp))
                InfoChip(icon = Icons.Default.LocationOn, text = "${doctor.distance} away")
                Spacer(modifier = Modifier.height(4.dp))
                InfoChip(icon = Icons.Default.Schedule, text = doctor.hours)
            }
        }
    }
}

@Composable
private fun InfoChip(icon: ImageVector, text: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
        Spacer(modifier = Modifier.width(4.dp))
        Text(text, fontSize = 12.sp, color = Color.Gray)
    }
}
