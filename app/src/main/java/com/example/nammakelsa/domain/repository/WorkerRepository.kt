package com.example.nammakelsa.domain.repository

import com.example.nammakelsa.domain.model.User
import kotlinx.coroutines.flow.Flow

interface WorkerRepository {
    fun getWorkers(): Flow<List<User>>
    suspend fun getWorkerById(id: String): User?
    suspend fun updateWorkerProfile(user: User): Result<Unit>
    suspend fun uploadWorkImage(uri: String): Result<String>
}
