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

data class LoginState(
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false,
    val error: String? = null,
    val isPasswordResetEmailSent: Boolean = false,
    val userRole: String? = null
)

class LoginViewModel : ViewModel() {

    var loginState by mutableStateOf(LoginState())
        private set

    fun login(email: String, password: String) {
        viewModelScope.launch {
            loginState = loginState.copy(isLoading = true, error = null)
            try {
                val authResult = Firebase.auth.signInWithEmailAndPassword(email, password).await()
                val user = authResult.user
                if (user != null) {
                    val userDoc = Firebase.firestore.collection("users").document(user.uid).get().await()
                    val role = userDoc.getString("role")
                    loginState = loginState.copy(isLoading = false, isSuccess = true, userRole = role)
                } else {
                    loginState = loginState.copy(isLoading = false, error = "User not found")
                }
            } catch (e: Exception) {
                loginState = loginState.copy(isLoading = false, error = e.message)
            }
        }
    }

    fun sendPasswordResetEmail(email: String) {
        viewModelScope.launch {
            loginState = loginState.copy(isLoading = true, error = null)
            try {
                Firebase.auth.sendPasswordResetEmail(email).await()
                loginState = loginState.copy(isLoading = false, isPasswordResetEmailSent = true)
            } catch (e: Exception) {
                loginState = loginState.copy(isLoading = false, error = e.message)
            }
        }
    }

    fun clearPasswordResetState() {
        loginState = loginState.copy(isPasswordResetEmailSent = false, error = null)
    }
}