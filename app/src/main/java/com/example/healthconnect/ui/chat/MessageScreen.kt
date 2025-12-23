package com.example.healthconnect.ui.chat

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Videocam
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

data class Message(
    val id: String,
    val text: String,
    val sender: String, // "patient" or "doctor"
    val timestamp: String
)

private val mockMessages = mutableListOf(
    Message("1", "Hello! How can I help you today?", "doctor", "9:30 AM"),
    Message("2", "Hi Doctor, I've been experiencing some chest discomfort for the past few days.", "patient", "9:32 AM"),
    Message("3", "I see. Can you describe the type of discomfort? Is it sharp or dull?", "doctor", "9:33 AM"),
    Message("4", "It's more of a dull ache, mostly when I take deep breaths or exercise.", "patient", "9:35 AM")
)

@Composable
fun MessageScreen(onBack: () -> Unit) {
    var messages by remember { mutableStateOf(mockMessages.toList()) }
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages) {
        listState.animateScrollToItem(messages.size)
    }

    Scaffold(
        topBar = { MessageHeader(onBack = onBack) },
        bottomBar = {
            MessageInput(value = inputText, onValueChange = { inputText = it }) {
                if (inputText.isNotBlank()) {
                    val newMessages = messages.toMutableList().apply {
                        add(Message(id = (messages.size + 1).toString(), text = inputText, sender = "patient", timestamp = "Now"))
                    }
                    messages = newMessages
                    inputText = ""
                }
            }
        },
        containerColor = Color(0xFFF9FAFB)
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier.fillMaxSize().padding(it).padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(vertical = 16.dp)
        ) {
            item {
                 DateSeparator()
                 Spacer(modifier = Modifier.height(16.dp))
            }
            items(messages) {
                MessageBubble(message = it)
            }
        }
    }
}

@Composable
private fun MessageHeader(onBack: () -> Unit) {
    Surface(shadowElevation = 4.dp) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Color(0xFF3B82F6), Color(0xFF14B8A6))
                    )
                )
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack, colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White.copy(0.2f)), modifier = Modifier.size(40.dp)) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
            Spacer(Modifier.width(12.dp))
            Box(modifier = Modifier.size(48.dp).background(Color.White.copy(0.2f), CircleShape), contentAlignment = Alignment.Center) {
                Text("SJ", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text("Dr. Sarah Johnson", fontWeight = FontWeight.Bold, color = Color.White)
                Text("Cardiologist", color = Color.White.copy(0.8f), fontSize = 12.sp)
            }
            IconButton(onClick = {}, colors = IconButtonDefaults.iconButtonColors(containerColor = Color.Transparent)){
                Icon(Icons.Default.Phone, contentDescription = "Call", tint = Color.White)
            }
             IconButton(onClick = {}, colors = IconButtonDefaults.iconButtonColors(containerColor = Color.Transparent)){
                Icon(Icons.Default.Videocam, contentDescription = "Video Call", tint = Color.White)
            }
            IconButton(onClick = {}, colors = IconButtonDefaults.iconButtonColors(containerColor = Color.Transparent)){
                Icon(Icons.Default.MoreVert, contentDescription = "More", tint = Color.White)
            }
        }
    }
}

@Composable
private fun MessageBubble(message: Message) {
    val isPatient = message.sender == "patient"
    val alignment = if (isPatient) Alignment.CenterEnd else Alignment.CenterStart
    val shape = if(isPatient) RoundedCornerShape(20.dp, 4.dp, 20.dp, 20.dp) else RoundedCornerShape(4.dp, 20.dp, 20.dp, 20.dp)
    val background = if(isPatient) Brush.horizontalGradient(listOf(Color(0xFF3B82F6), Color(0xFF14B8A6))) else Brush.horizontalGradient(listOf(Color.White, Color.White))
    
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = alignment) {
        Column(horizontalAlignment = if(isPatient) Alignment.End else Alignment.Start) {
            Surface(shape = shape, modifier = Modifier.padding(horizontal = 8.dp)) {
                Text(
                    text = message.text,
                    modifier = Modifier.background(background).padding(vertical = 12.dp, horizontal = 16.dp),
                    color = if (isPatient) Color.White else Color(0xFF374151),
                    fontSize = 14.sp
                )
            }
            Text(message.timestamp, fontSize = 10.sp, color = Color.Gray, modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp))
        }
    }
}

@Composable
private fun DateSeparator(){
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center){
        Text("Today", modifier = Modifier.background(Color(0xFFE5E7EB), RoundedCornerShape(12.dp)).padding(horizontal = 12.dp, vertical = 4.dp), fontSize = 12.sp, color = Color.Gray)
    }
}

@Composable
private fun MessageInput(value: String, onValueChange: (String) -> Unit, onSend: () -> Unit) {
    var isTyping by remember { mutableStateOf(false) }

    LaunchedEffect(isTyping) {
        if (isTyping) {
            delay(2000)
            isTyping = false
        }
    }

    Surface(shadowElevation = 8.dp, color = Color.White) {
        Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(listOf("Yes, that works", "Can we reschedule?", "Thank you, Doctor!")) {
                    QuickReplyChip(text = it, onClick = { onValueChange(it) })
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextField(
                    value = value,
                    onValueChange = onValueChange,
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Type a message...") },
                    shape = RoundedCornerShape(16.dp),
                    colors = TextFieldDefaults.colors(
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
                Spacer(Modifier.width(8.dp))
                IconButton(
                    onClick = {
                        onSend()
                        isTyping = true
                    },
                    modifier = Modifier.size(48.dp),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = if(value.isNotBlank()) Color(0xFF3B82F6) else Color(0xFFE5E7EB)
                    )
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = Color.White)
                }
            }
        }
    }
}

@Composable
private fun QuickReplyChip(text: String, onClick: () -> Unit) {
    OutlinedButton(onClick = onClick, shape = CircleShape, colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF374151)), border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp)) {
        Text(text, fontSize = 12.sp)
    }
}

@Composable
fun TypingIndicator() {
    Row(
        modifier = Modifier
            .padding(vertical = 8.dp, horizontal = 12.dp)
            .background(Color(0xFFF3F4F6), RoundedCornerShape(20.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        (1..3).forEach { index ->
            val animatable = remember { Animatable(0f) }
            LaunchedEffect(Unit) {
                delay(index * 150L)
                animatable.animateTo(
                    targetValue = 1f,
                    animationSpec = infiniteRepeatable(
                        animation = tween(durationMillis = 600, delayMillis = 200),
                        repeatMode = RepeatMode.Reverse
                    )
                )
            }
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .scale(animatable.value)
                    .clip(CircleShape)
                    .background(Color.Gray)
            )
        }
    }
}