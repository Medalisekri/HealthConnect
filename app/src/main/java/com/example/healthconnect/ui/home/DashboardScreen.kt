package com.example.healthconnect.ui.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.TrendingUp
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SportsGymnastics
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.healthconnect.data.profile.ProfileViewModel

@Composable
fun DashboardScreen(
    onNavigateToProfile: () -> Unit,
    onNavigateToHome: () -> Unit,
    onNavigateToSchedule: () -> Unit,
    onNavigateToMap: () -> Unit,
    profileViewModel: ProfileViewModel = viewModel()
) {
    var activeTab by remember { mutableStateOf("overview") }
    val scrollState = rememberScrollState()
    val userProfile = profileViewModel.userProfile

    val headerGradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFF3B82F6), Color(0xFF14B8A6))
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9FAFB))
            .verticalScroll(scrollState)
    ) {
        // Header
        Box {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(240.dp)
                    .background(
                        brush = headerGradient,
                        shape = RoundedCornerShape(bottomStart = 48.dp, bottomEnd = 48.dp)
                    )
            )
            Column(modifier = Modifier.padding(start = 24.dp, end = 24.dp, top = 32.dp)) {
                // Top Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Welcome back,", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                        Text(userProfile.name, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        IconButton(
                            onClick = onNavigateToMap,
                            colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White.copy(alpha = 0.2f))
                        ) {
                            Icon(Icons.Default.Map, contentDescription = "Map", tint = Color.White)
                        }
                        IconButton(
                            onClick = onNavigateToProfile,
                            colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White.copy(alpha = 0.2f))
                        ) {
                            Icon(Icons.Default.Person, contentDescription = "Profile", tint = Color.White)
                        }
                    }
                }
                Spacer(modifier = Modifier.height(32.dp))

                // Quick Stats
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    QuickStat(label = "Appointments", value = "5", icon = Icons.Default.CalendarMonth, modifier = Modifier.weight(1f))
                    QuickStat(label = "Active Days", value = "28", icon = Icons.AutoMirrored.Filled.TrendingUp, modifier = Modifier.weight(1f))
                }

                Spacer(modifier = Modifier.height(32.dp))

                // Tabs
                TabRow(activeTab = activeTab, onTabChange = { activeTab = it })
            }
        }

        // Content based on tab
        Column(modifier = Modifier.padding(24.dp)) {
            if (activeTab == "overview") {
                OverviewTab(onNavigateToHome = onNavigateToHome, onNavigateToSchedule = onNavigateToSchedule)
            } else {
                AppointmentsTab()
            }
        }
    }
}

@Composable
private fun QuickStat(label: String, value: String, icon: ImageVector, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .shadow(4.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.2f))
            .padding(16.dp)
    ) {
        Column {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(24.dp).padding(bottom = 8.dp))
            Text(label, color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
            Text(value, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }
    }
}

@Composable
private fun TabRow(activeTab: String, onTabChange: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp, RoundedCornerShape(16.dp))
            .background(Color.White, RoundedCornerShape(16.dp))
            .padding(4.dp)
    ) {
        TabButton(text = "Overview", isSelected = activeTab == "overview", onClick = { onTabChange("overview") }, modifier = Modifier.weight(1f))
        TabButton(text = "Appointments", isSelected = activeTab == "appointments", onClick = { onTabChange("appointments") }, modifier = Modifier.weight(1f))
    }
}

@Composable
private fun TabButton(text: String, isSelected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val background = if (isSelected) {
        Brush.horizontalGradient(colors = listOf(Color(0xFF3B82F6), Color(0xFF14B8A6)))
    } else {
        Brush.horizontalGradient(colors = listOf(Color.Transparent, Color.Transparent))
    }
    Button(
        onClick = onClick,
        modifier = modifier.height(48.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, contentColor = if(isSelected) Color.White else Color(0xFF4B5563)),
        contentPadding = PaddingValues()
    ) {
        Box(modifier = Modifier.fillMaxSize().background(background, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Text(text, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun OverviewTab(onNavigateToHome: () -> Unit, onNavigateToSchedule: () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        // Next Appointment
        Card(
            modifier = Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFF3B82F6))
        ) {
            Column(Modifier.padding(24.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Next Appointment", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = Color.White)
                }
                Spacer(Modifier.height(16.dp))
                Text("Dr. Sarah Johnson", color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Text("Cardiologist", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = Color.White.copy(alpha = 0.8f), modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("Dec 15, 2025", color = Color.White, fontSize = 14.sp)
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Schedule, contentDescription = null, tint = Color.White.copy(alpha = 0.8f), modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(4.dp))
                        Text("10:00 AM", color = Color.White, fontSize = 14.sp)
                    }
                }
            }
        }
        
        // Quick Actions
        Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White)) {
             Column(Modifier.padding(24.dp)) {
                Text("Quick Actions", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
                Spacer(Modifier.height(16.dp))
                QuickAction(text = "Find Doctors", icon = Icons.Default.Map, color = Color(0xFF3B82F6), onClick = onNavigateToHome)
                Spacer(modifier = Modifier.height(12.dp))
                QuickAction(text = "Book Appointment", icon = Icons.Default.CalendarMonth, color = Color(0xFF14B8A6), onClick = onNavigateToSchedule)
                 Spacer(modifier = Modifier.height(12.dp))
                 QuickAction(text = "Health Records", icon = Icons.Default.SportsGymnastics, color = Color(0xFF8B5CF6), onClick = { /* TODO */ })
            }
        }
    }
}

@Composable
private fun QuickAction(text: String, icon: ImageVector, color: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(16.dp)).clickable(onClick = onClick).background(color.copy(alpha = 0.1f)).padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.size(40.dp).background(color, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = Color.White, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(16.dp))
        Text(text, color = Color(0xFF1F2937), fontWeight = FontWeight.SemiBold)
        Spacer(Modifier.weight(1f))
        Icon(Icons.Default.ChevronRight, contentDescription = null, tint = Color(0xFF9CA3AF))
    }
}

@Composable
private fun AppointmentsTab() {
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Text("Upcoming Appointments", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
            Text("2 total", color = Color(0xFF6B7280), fontSize = 14.sp)
        }

        AppointmentCard(doctor = "Dr. Sarah Johnson", specialty = "Cardiologist", date = "Dec 15, 2025", time = "10:00 AM")
        AppointmentCard(doctor = "Dr. Michael Chen", specialty = "Pediatrician", date = "Dec 18, 2025", time = "2:30 PM")
    }
}

@Composable
private fun AppointmentCard(doctor: String, specialty: String, date: String, time: String) {
    Surface(
        modifier = Modifier.fillMaxWidth().shadow(8.dp, RoundedCornerShape(24.dp)),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        onClick = {}
    ) {
        Column(Modifier.padding(20.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                 Column {
                     Text(doctor, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF1F2937))
                     Text(specialty, color = Color(0xFF3B82F6), fontSize = 14.sp)
                 }
                Box(modifier = Modifier.background(Color(0xFFDCFCE7), CircleShape).padding(horizontal = 12.dp, vertical = 4.dp)) {
                    Text("Upcoming", color = Color(0xFF16A34A), fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.CalendarMonth, contentDescription = null, tint = Color(0xFF6B7280), modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(date, color = Color(0xFF6B7280), fontSize = 14.sp)
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Schedule, contentDescription = null, tint = Color(0xFF6B7280), modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(time, color = Color(0xFF6B7280), fontSize = 14.sp)
                }
            }
            Spacer(Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = { /*TODO*/ },
                    modifier = Modifier.weight(1f).height(40.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFEFF6FF), contentColor = Color(0xFF3B82F6))
                ) {
                    Text("Reschedule", fontSize = 14.sp, fontWeight = FontWeight.SemiBold)
                }
                IconButton(
                    onClick = { /*TODO*/ },
                    modifier = Modifier.size(40.dp),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color(0xFFF0FDF4), contentColor = Color(0xFF16A34A))
                ) {
                    Icon(Icons.Default.Phone, contentDescription = "Call")
                }
            }
        }
    }
}
