package com.example.healthconnect.data.doctor

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

// Represents the availability data stored in the 'doctors' collection
data class AvailabilityData(
    val workingDays: List<String> = emptyList(),
    val startTime: String = "09:00",
    val endTime: String = "17:00"
)

class AvailabilityViewModel : ViewModel() {

    private val _availability = MutableStateFlow(AvailabilityData())
    val availability = _availability.asStateFlow()

    private val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    init {
        fetchAvailability()
    }

    private fun fetchAvailability() {
        viewModelScope.launch {
            val userId = auth.currentUser?.uid
            if (userId != null) {
                try {
                    val document = firestore.collection("doctors").document(userId).get().await()
                    val data = document.toObject(AvailabilityData::class.java)
                    if (data != null) {
                        _availability.value = data
                    }
                } catch (e: Exception) {
                    // Handle error
                }
            }
        }
    }

    fun updateAvailability(workingDays: List<String>, startTime: String, endTime: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val userId = auth.currentUser?.uid
            if (userId != null) {
                val updates = mapOf(
                    "workingDays" to workingDays,
                    "startTime" to startTime,
                    "endTime" to endTime
                )
                try {
                    firestore.collection("doctors").document(userId).update(updates).await()
                    fetchAvailability() // Refresh data
                    onResult(true)
                } catch (e: Exception) {
                    onResult(false)
                }
            }
        }
    }
}