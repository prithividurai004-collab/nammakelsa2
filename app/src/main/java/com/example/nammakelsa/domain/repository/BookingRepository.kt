package com.example.nammakelsa.domain.repository

import com.example.nammakelsa.domain.model.Booking
import kotlinx.coroutines.flow.Flow

interface BookingRepository {
    fun getBookingsByUserId(userId: String): Flow<List<Booking>>
    suspend fun createBooking(booking: Booking): Result<Unit>
    suspend fun updateBookingStatus(bookingId: String, status: String): Result<Unit>
}
