package com.example.healthconnect.data.profile

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.auth.auth
import com.google.firebase.firestore.firestore
import com.google.firebase.Firebase
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

data class UserProfile(
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val address: String = ""
)

class ProfileViewModel : ViewModel() {

    var userProfile by mutableStateOf(UserProfile())
        private set

    init {
        fetchUserProfile()
    }

    private fun fetchUserProfile() {
        viewModelScope.launch {
            val userId = Firebase.auth.currentUser?.uid
            if (userId != null) {
                try {
                    val document = Firebase.firestore.collection("users").document(userId).get().await()
                    val profile = document.toObject(UserProfile::class.java)
                    if (profile != null) {
                        userProfile = profile
                    }
                } catch (e: Exception) {
                    // Handle error
                }
            }
        }
    }

    fun updateProfile(name: String, phone: String, address: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val userId = Firebase.auth.currentUser?.uid
            if (userId != null) {
                val updates = mapOf(
                    "name" to name,
                    "phone" to phone,
                    "address" to address
                )
                try {
                    Firebase.firestore.collection("users").document(userId).update(updates).await()
                    fetchUserProfile() // Refresh data
                    onResult(true)
                } catch (e: Exception) {
                    onResult(false)
                }
            }
        }
    }
}