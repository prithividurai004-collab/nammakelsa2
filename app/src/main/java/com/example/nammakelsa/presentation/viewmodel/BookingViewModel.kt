package com.example.nammakelsa.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammakelsa.domain.model.Booking
import com.example.nammakelsa.domain.repository.AuthRepository
import com.example.nammakelsa.domain.repository.BookingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookingViewModel @Inject constructor(
    private val bookingRepository: BookingRepository,
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _bookings = MutableStateFlow<List<Booking>>(emptyList())
    val bookings = _bookings.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    init {
        fetchBookings()
    }

    private fun fetchBookings() {
        viewModelScope.launch {
            _isLoading.value = true
            val currentUserId = authRepository.getCurrentUserId() ?: "guest_user"
            bookingRepository.getBookingsByUserId(currentUserId).collectLatest {
                _bookings.value = it
                _isLoading.value = false // Stop loading as soon as we have any data (dummy or real)
            }
        }
    }
}
