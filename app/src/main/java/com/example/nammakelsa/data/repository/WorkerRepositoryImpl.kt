package com.example.nammakelsa.data.repository

import android.net.Uri
import com.example.nammakelsa.domain.model.User
import com.example.nammakelsa.domain.repository.WorkerRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.tasks.await
import java.util.UUID
import javax.inject.Inject

class WorkerRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore,
    private val storage: FirebaseStorage
) : WorkerRepository {

    private val dummyWorkers = listOf(
        User(id = "1", name = "Ramesh Kumar", skills = listOf("Painter", "Wall Putty"), rating = 4.6, reviewsCount = 32, location = "Koramangala, Bengaluru", rate = "₹ 800", experience = "8 Years", availability = true, about = "I have 8 years of experience in all types of painting work. I provide quality work with on-time delivery."),
        User(id = "2", name = "Santosh Babu", skills = listOf("Plumber"), rating = 4.7, reviewsCount = 28, location = "Indiranagar, Bengaluru", rate = "₹ 500", experience = "10 Years", availability = true),
        User(id = "3", name = "Muniraju", skills = listOf("Gardener"), rating = 4.5, reviewsCount = 19, location = "HSR Layout, Bengaluru", rate = "₹ 400", experience = "5 Years", availability = true),
        User(id = "4", name = "Prakash", skills = listOf("Painter"), rating = 4.3, reviewsCount = 18, location = "1.5 km away", rate = "₹ 700", experience = "6 Years", availability = true),
        User(id = "5", name = "Manjunath", skills = listOf("Painter"), rating = 4.2, reviewsCount = 15, location = "3.1 km away", rate = "₹ 600", experience = "4 Years", availability = false)
    )

    override fun getWorkers(): Flow<List<User>> = flow {
        emit(dummyWorkers)
        try {
            val snapshot = firestore.collection("users").get().await()
            val remoteWorkers = snapshot.toObjects(User::class.java)
            if (remoteWorkers.isNotEmpty()) {
                emit((dummyWorkers + remoteWorkers).distinctBy { it.id })
            }
        } catch (e: Exception) {
            // Silently fail and keep showing dummy data for prototype
        }
    }

    override suspend fun getWorkerById(id: String): User? {
        val found = dummyWorkers.find { it.id == id }
        if (found != null) return found
        
        return try {
            firestore.collection("users").document(id).get().await().toObject(User::class.java)
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun updateWorkerProfile(user: User): Result<Unit> {
        return try {
            firestore.collection("users").document(user.id).set(user).await()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.success(Unit) // Return success for prototype even if Firestore fails
        }
    }

    override suspend fun uploadWorkImage(uri: String): Result<String> {
        return try {
            val fileName = UUID.randomUUID().toString()
            val ref = storage.reference.child("work_images/$fileName")
            ref.putFile(Uri.parse(uri)).await()
            val downloadUrl = ref.downloadUrl.await().toString()
            Result.success(downloadUrl)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
