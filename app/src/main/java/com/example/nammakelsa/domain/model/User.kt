package com.example.nammakelsa.domain.model

enum class UserRole { CUSTOMER, WORKER }

data class User(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val role: UserRole = UserRole.CUSTOMER,
    val profileImage: String = "",
    val location: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    // Worker specific fields
    val skills: List<String> = emptyList(),
    val experience: String = "",
    val rate: String = "",
    val availability: Boolean = true,
    val rating: Double = 0.0,
    val reviewsCount: Int = 0,
    val workGallery: List<String> = emptyList(),
    val about: String = ""
)
