package com.example.nammakelsa.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammakelsa.domain.model.User
import com.example.nammakelsa.domain.model.UserRole
import com.example.nammakelsa.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser = _currentUser.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    init {
        checkUser()
    }

    private fun checkUser() {
        val userId = repository.getCurrentUserId()
        if (userId != null) {
            viewModelScope.launch {
                repository.getUserData(userId).onSuccess {
                    _currentUser.value = it
                }
            }
        }
    }

    fun register(name: String, phone: String, role: UserRole) {
        val userId = repository.getCurrentUserId() ?: return
        val user = User(id = userId, name = name, phone = phone, role = role)
        viewModelScope.launch {
            _isLoading.value = true
            repository.saveUserData(user).onSuccess {
                _currentUser.value = user
            }
            _isLoading.value = false
        }
    }

    fun logout() {
        viewModelScope.launch {
            repository.logout()
            _currentUser.value = null
        }
    }
}
