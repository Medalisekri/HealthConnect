package com.example.healthconnect.ui.results

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.firestore
import com.google.firebase.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

// A simplified data class for displaying doctors in the results list
data class DoctorResult(
    val id: String,
    val name: String,
    val specialty: String,
    val rating: Double,
    val distance: String // This would be calculated in a real app
)

class ResultsViewModel : ViewModel() {

    private val _doctors = MutableStateFlow<List<DoctorResult>>(emptyList())
    val doctors = _doctors.asStateFlow()

    fun fetchDoctors(specialty: String?) {
        viewModelScope.launch {
            try {
                var query = Firebase.firestore.collection("doctors").limit(20) // Get the first 20 doctors

                // If a specialty is provided, filter by it
                if (!specialty.isNullOrEmpty()) {
                    query = query.whereEqualTo("specialty", specialty)
                }

                val snapshot = query.get().await()
                val doctorList = snapshot.documents.mapNotNull { doc ->
                    DoctorResult(
                        id = doc.id,
                        name = doc.getString("name") ?: "",
                        specialty = doc.getString("specialty") ?: "",
                        rating = doc.getDouble("rating") ?: 0.0,
                        distance = "1.2 km" // Placeholder, would be calculated in a real app
                    )
                }
                _doctors.value = doctorList
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}