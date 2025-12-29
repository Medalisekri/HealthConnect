package com.example.healthconnect.data.admin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.firestore.firestore
import com.google.firebase.Firebase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

data class UserData(val id: String, val name: String, val email: String)

class AdminViewModel : ViewModel() {

    private val _users = MutableStateFlow<List<UserData>>(emptyList())
    val users = _users.asStateFlow()

    fun fetchUsersByRole(role: String) {
        viewModelScope.launch {
            try {
                val snapshot = Firebase.firestore.collection("users")
                    .whereEqualTo("role", role)
                    .get()
                    .await()
                
                val userList = snapshot.documents.mapNotNull { doc ->
                    UserData(
                        id = doc.id,
                        name = doc.getString("name") ?: "No Name",
                        email = doc.getString("email") ?: "No Email"
                    )
                }
                _users.value = userList
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}