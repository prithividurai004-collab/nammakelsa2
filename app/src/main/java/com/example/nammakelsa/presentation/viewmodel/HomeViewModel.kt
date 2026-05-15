package com.example.nammakelsa.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.nammakelsa.domain.model.User
import com.example.nammakelsa.domain.repository.WorkerRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: WorkerRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()

    private val _selectedSkill = MutableStateFlow<String?>(null)
    val selectedSkill = _selectedSkill.asStateFlow()

    private val _workers = MutableStateFlow<List<User>>(emptyList())
    
    val workers: StateFlow<List<User>> = combine(_workers, _searchQuery, _selectedSkill) { workers, query, skill ->
        workers.filter { worker ->
            val matchesQuery = query.isEmpty() || 
                worker.name.contains(query, ignoreCase = true) || 
                worker.skills.any { it.contains(query, ignoreCase = true) }
            val matchesSkill = skill == null || worker.skills.contains(skill)
            matchesQuery && matchesSkill
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList<User>())

    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()

    init {
        fetchWorkers()
    }

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onSkillSelected(skill: String?) {
        _selectedSkill.value = if (_selectedSkill.value == skill) null else skill
    }

    private fun fetchWorkers() {
        viewModelScope.launch {
            _isLoading.value = true
            repository.getWorkers().collect {
                _workers.value = it
                _isLoading.value = false
            }
        }
    }
}
