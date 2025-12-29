package com.example.healthconnect.data.auth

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

data class SignupState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null
)

class SignupViewModel : ViewModel() {

    var signupState by mutableStateOf(SignupState())
        private set

    fun signup(email: String, password: String, role: String, userDetails: Map<String, Any>) {
        viewModelScope.launch {
            signupState = signupState.copy(isLoading = true, error = null)
            try {
                val authResult = Firebase.auth.createUserWithEmailAndPassword(email, password).await()
                val user = authResult.user
                if (user != null) {
                    // Create the main user document in the "users" collection
                    val userDocument = userDetails.toMutableMap()
                    userDocument["email"] = email
                    userDocument["role"] = role
                    Firebase.firestore.collection("users").document(user.uid).set(userDocument).await()

                    // If the user is a doctor, create a separate document in the "doctors" collection
                    if (role == "doctor") {
                        Firebase.firestore.collection("doctors").document(user.uid).set(userDetails).await()
                    }
                }
                signupState = signupState.copy(isLoading = false, isSuccess = true)
            } catch (e: Exception) {
                signupState = signupState.copy(isLoading = false, error = e.message)
            }
        }
    }
}