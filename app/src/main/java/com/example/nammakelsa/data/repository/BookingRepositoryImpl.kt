package com.example.nammakelsa.data.repository

import com.example.nammakelsa.domain.model.Booking
import com.example.nammakelsa.domain.model.BookingStatus
import com.example.nammakelsa.domain.repository.BookingRepository
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.tasks.await
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BookingRepositoryImpl @Inject constructor(
    private val firestore: FirebaseFirestore
) : BookingRepository {

    // Internal state to hold bookings for instant UI updates during the prototype demo
    private val localBookings = MutableStateFlow<List<Booking>>(listOf(
        Booking(
            id = "dummy1",
            customerId = "guest_user",
            workerId = "1",
            workerName = "Ramesh Kumar",
            skill = "Painter",
            status = BookingStatus.ACCEPTED,
            date = "Oct 24, 2023",
            timeSlot = "09:00 AM",
            timestamp = System.currentTimeMillis()
        ),
        Booking(
            id = "dummy2",
            customerId = "guest_user",
            workerId = "2",
            workerName = "Santosh Babu",
            skill = "Plumber",
            status = BookingStatus.ACCEPTED,
            date = "Oct 25, 2023",
            timeSlot = "11:00 AM",
            timestamp = System.currentTimeMillis() - 86400000
        )
    ))

    override fun getBookingsByUserId(userId: String): Flow<List<Booking>> {
        val remoteFlow = callbackFlow {
            try {
                val subscription = firestore.collection("bookings")
                    .whereEqualTo("customerId", userId)
                    .addSnapshotListener { snapshot, _ ->
                        val remote = snapshot?.toObjects(Booking::class.java) ?: emptyList()
                        trySend(remote)
                    }
                awaitClose { subscription.remove() }
            } catch (e: Exception) {
                trySend(emptyList())
                awaitClose { }
            }
        }.onStart { emit(emptyList()) } // Unblocks the 'combine' operator immediately

        return combine(localBookings, remoteFlow) { local, remote ->
            (local + remote)
                // Filter for current user, but always include dummy bookings for the prototype demo
                .filter { it.customerId == userId || it.customerId == "guest_user" }
                .distinctBy { it.id }
                .sortedByDescending { it.timestamp }
        }
    }

    override suspend fun createBooking(booking: Booking): Result<Unit> {
        // Update local state immediately so the user sees their booking instantly
        localBookings.value = localBookings.value + booking.copy(status = BookingStatus.ACCEPTED)
        
        // Sync with Firebase in the background
        try {
            firestore.collection("bookings").document(booking.id).set(booking.copy(status = BookingStatus.ACCEPTED))
        } catch (e: Exception) {
            // Silently ignore network errors for prototype stability
        }
        return Result.success(Unit)
    }

    override suspend fun updateBookingStatus(bookingId: String, status: String): Result<Unit> {
        val currentList = localBookings.value.toMutableList()
        val index = currentList.indexOfFirst { it.id == bookingId }
        if (index != -1) {
            val updated = currentList[index].copy(status = BookingStatus.valueOf(status))
            currentList[index] = updated
            localBookings.value = currentList
        }

        try {
            firestore.collection("bookings").document(bookingId).update("status", status)
        } catch (e: Exception) { }
        
        return Result.success(Unit)
    }
}
