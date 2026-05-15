package com.example.nammakelsa.domain.repository

import com.example.nammakelsa.domain.model.User

interface AuthRepository {
    fun getCurrentUserId(): String?
    suspend fun getUserData(userId: String): Result<User?>
    suspend fun saveUserData(user: User): Result<Unit>
    suspend fun logout()
}
