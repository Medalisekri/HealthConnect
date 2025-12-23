package com.example.healthconnect.ui.schedule

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ScheduleScreen(
    onBack: () -> Unit,
    onConfirm: () -> Unit,
    isReschedule: Boolean = false
) {
    var selectedDate by remember { mutableStateOf<String?>(null) }
    var selectedTime by remember { mutableStateOf<String?>(null) }
    var selectedReason by remember { mutableStateOf("General Checkup") }
    val isFormValid = selectedDate != null && selectedTime != null

    val headerGradient = Brush.horizontalGradient(
        colors = listOf(Color(0xFF3B82F6), Color(0xFF14B8A6))
    )

    Column(Modifier.fillMaxSize().background(Color(0xFFF9FAFB))) {
        // Header
        Header(headerGradient, onBack, isReschedule)

        Column(Modifier.verticalScroll(rememberScrollState()).padding(bottom = 100.dp)) {
            // Date Selection
            DateSelection(selectedDate) { selectedDate = it }
            // Time Selection
            TimeSelection(selectedTime) { selectedTime = it }
            // Reason For Visit
            ReasonSelection(selectedReason) { selectedReason = it }
            // Appointment Summary
            if (isFormValid) {
                AppointmentSummary(selectedDate!!, selectedTime!!)
            }
        }
    }

    // Confirm Button
    Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.BottomCenter) {
        Button(
            onClick = onConfirm,
            modifier = Modifier.fillMaxWidth().height(56.dp).shadow(if(isFormValid) 8.dp else 0.dp, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent, disabledContainerColor = Color(0xFFE5E7EB)),
            enabled = isFormValid,
            contentPadding = PaddingValues()
        ) {
            Box(
                modifier = Modifier.fillMaxSize().background(if(isFormValid) headerGradient else Brush.horizontalGradient(listOf(Color.Transparent, Color.Transparent))),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    if (isReschedule) "Confirm Reschedule" else "Confirm Appointment",
                    color = if(isFormValid) Color.White else Color(0xFF9CA3AF),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun Header(headerGradient: Brush, onBack: () -> Unit, isReschedule: Boolean) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                brush = headerGradient,
                shape = RoundedCornerShape(bottomStart = 48.dp, bottomEnd = 48.dp)
            )
            .padding(start = 24.dp, end = 24.dp, top = 32.dp, bottom = 24.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.size(40.dp),
                    colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White.copy(alpha = 0.2f))
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                }
                Spacer(Modifier.width(16.dp))
                Text(
                    if (isReschedule) "Reschedule Appointment" else "Schedule Appointment",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(16.dp))
                    .padding(16.dp)
            ) {
                Column {
                    Text("Dr. Sarah Johnson", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    Text("Cardiologist", color = Color.White.copy(alpha = 0.8f), fontSize = 14.sp)
                }
            }
        }
    }
}

@Composable
private fun DateSelection(selectedDate: String?, onDateSelected: (String) -> Unit) {
    val availableDates = listOf(
        "Dec 12" to "Thu", "Dec 13" to "Fri", "Dec 16" to "Mon", "Dec 17" to "Tue", "Dec 18" to "Wed"
    )

    Column(Modifier.padding(24.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CalendarMonth, contentDescription = "Date", tint = Color(0xFF3B82F6))
            Spacer(Modifier.width(8.dp))
            Text("Select Date", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
        }
        Spacer(Modifier.height(16.dp))
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(availableDates) { (date, dayName) ->
                val isSelected = selectedDate == date
                DateChip(date, dayName, isSelected, onDateSelected)
            }
        }
    }
}

@Composable
private fun DateChip(date: String, dayName: String, isSelected: Boolean, onDateSelected: (String) -> Unit) {
    val (month, day) = date.split(" ")
    Surface(
        modifier = Modifier.width(80.dp),
        shape = RoundedCornerShape(16.dp),
        color = if (isSelected) Color(0xFF3B82F6) else Color.White,
        border = if (!isSelected) ButtonDefaults.outlinedButtonBorder else null,
        shadowElevation = if (isSelected) 8.dp else 2.dp,
        onClick = { onDateSelected(date) }
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(dayName, fontSize = 12.sp, color = if (isSelected) Color.White.copy(alpha = 0.8f) else Color(0xFF6B7280))
            Text(day, fontWeight = FontWeight.Bold, fontSize = 18.sp, color = if (isSelected) Color.White else Color(0xFF1F2937))
            Text(month, fontSize = 12.sp, color = if (isSelected) Color.White.copy(alpha = 0.8f) else Color(0xFF6B7280))
        }
    }
}

@Composable
private fun TimeSelection(selectedTime: String?, onTimeSelected: (String) -> Unit) {
    val timeSlots = listOf("09:00 AM", "09:30 AM", "10:30 AM", "11:00 AM", "02:00 PM", "02:30 PM", "03:00 PM", "03:30 PM", "04:00 PM")

    Column(Modifier.padding(horizontal = 24.dp, vertical = 16.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Schedule, contentDescription = "Time", tint = Color(0xFF14B8A6))
            Spacer(Modifier.width(8.dp))
            Text("Select Time", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
        }
        Spacer(Modifier.height(16.dp))
        LazyVerticalGrid(columns = GridCells.Fixed(3), horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.height(200.dp)) {
            items(timeSlots) { time ->
                val isSelected = selectedTime == time
                TimeChip(time, isSelected, onTimeSelected)
            }
        }
    }
}

@Composable
private fun TimeChip(time: String, isSelected: Boolean, onTimeSelected: (String) -> Unit) {
     Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (isSelected) Color(0xFF14B8A6) else Color.White,
        border = if (!isSelected) ButtonDefaults.outlinedButtonBorder else null,
        shadowElevation = if (isSelected) 8.dp else 2.dp,
        onClick = { onTimeSelected(time) }
    ) {
         Box(modifier = Modifier.padding(16.dp), contentAlignment = Alignment.Center) {
             Text(time, color = if (isSelected) Color.White else Color(0xFF374151), fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
         }
    }
}

@Composable
private fun ReasonSelection(selectedReason: String, onReasonSelected: (String) -> Unit) {
    val reasons = listOf("General Checkup", "Follow-up Visit", "New Patient Consultation", "Lab Results Review")
    Column(Modifier.padding(horizontal = 24.dp, vertical = 16.dp)) {
        Text("Reason for Visit", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
        Spacer(Modifier.height(16.dp))
        reasons.forEach { reason ->
            val isSelected = selectedReason == reason
            ReasonChip(reason, isSelected, onReasonSelected)
            Spacer(Modifier.height(12.dp))
        }
    }
}

@Composable
private fun ReasonChip(reason: String, isSelected: Boolean, onReasonSelected: (String) -> Unit) {
    val borderColor = if (isSelected) Color(0xFF3B82F6) else Color(0xFFE5E7EB)
    val backgroundColor = if (isSelected) Color(0xFFEFF6FF) else Color.White
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
            .background(backgroundColor, RoundedCornerShape(16.dp))
            .clickable { onReasonSelected(reason) }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(reason, color = if(isSelected) Color(0xFF2563EB) else Color(0xFF374151), fontWeight = FontWeight.SemiBold)
        if (isSelected) {
            Icon(Icons.Default.CheckCircle, contentDescription = "Selected", tint = Color(0xFF3B82F6))
        }
    }
}

@Composable
private fun AppointmentSummary(date: String, time: String) {
    Column(Modifier.padding(horizontal = 24.dp, vertical = 16.dp)) {
        Text("Appointment Summary", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1F2937))
        Spacer(Modifier.height(16.dp))
        Surface(shape = RoundedCornerShape(24.dp), color = Color.White, shadowElevation = 4.dp, modifier = Modifier.fillMaxWidth()) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
                SummaryRow(icon = Icons.Default.CalendarMonth, label = "Date & Time", value = "$date, $time", iconBg = Color(0xFFEFF6FF), iconTint = Color(0xFF3B82F6))
                SummaryRow(icon = Icons.Default.LocationOn, label = "Location", value = "123 Medical Plaza, New York, NY", iconBg = Color(0xFFF0FDF4), iconTint = Color(0xFF22C55E))
            }
        }
    }
}

@Composable
private fun SummaryRow(icon: ImageVector, label: String, value: String, iconBg: Color, iconTint: Color) {
     Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.size(40.dp).background(iconBg, RoundedCornerShape(12.dp)), contentAlignment = Alignment.Center) {
            Icon(icon, contentDescription = null, tint = iconTint, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(16.dp))
        Column {
            Text(label, color = Color(0xFF6B7280), fontSize = 14.sp)
            Text(value, color = Color(0xFF1F2937), fontWeight = FontWeight.SemiBold, fontSize = 15.sp)
        }
    }
}
