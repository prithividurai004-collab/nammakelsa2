package com.example.nammakelsa.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammakelsa.domain.model.Booking
import com.example.nammakelsa.domain.model.BookingStatus
import com.example.nammakelsa.domain.model.User
import com.example.nammakelsa.domain.repository.AuthRepository
import com.example.nammakelsa.domain.repository.BookingRepository
import com.example.nammakelsa.domain.repository.WorkerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class WorkerProfileViewModel @Inject constructor(
    private val repository: WorkerRepository,
    private val bookingRepository: BookingRepository,
    private val authRepository: AuthRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val workerId: String = checkNotNull(savedStateHandle["workerId"])

    private val _worker = MutableStateFlow<User?>(null)
    val worker = _worker.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    private val _isBooking = MutableStateFlow(false)
    val isBooking = _isBooking.asStateFlow()

    private val _bookingSuccess = MutableStateFlow(false)
    val bookingSuccess = _bookingSuccess.asStateFlow()

    init {
        fetchWorker()
    }

    private fun fetchWorker() {
        viewModelScope.launch {
            _isLoading.value = true
            _worker.value = repository.getWorkerById(workerId)
            _isLoading.value = false
        }
    }

    fun bookWorker(date: String, timeSlot: String) {
        val currentWorker = _worker.value ?: return
        val currentUserId = authRepository.getCurrentUserId() ?: "guest_user"
        
        viewModelScope.launch {
            _isBooking.value = true
            val booking = Booking(
                id = UUID.randomUUID().toString(),
                customerId = currentUserId,
                workerId = currentWorker.id,
                workerName = currentWorker.name,
                skill = currentWorker.skills.firstOrNull() ?: "General",
                status = BookingStatus.ACCEPTED,
                date = date,
                timeSlot = timeSlot
            )
            
            // Short timeout for prototype to ensure the user isn't stuck
            withTimeoutOrNull(1000) {
                bookingRepository.createBooking(booking)
            }
            
            _bookingSuccess.value = true
            _isBooking.value = false
        }
    }
}
