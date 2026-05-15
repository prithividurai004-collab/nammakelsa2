package com.example.nammakelsa.domain.model

enum class BookingStatus { PENDING, ACCEPTED, REJECTED, COMPLETED }

data class Booking(
    val id: String = "",
    val customerId: String = "",
    val workerId: String = "",
    val workerName: String = "",
    val skill: String = "",
    val status: BookingStatus = BookingStatus.PENDING,
    val date: String = "",
    val timeSlot: String = "",
    val timestamp: Long = System.currentTimeMillis()
)
