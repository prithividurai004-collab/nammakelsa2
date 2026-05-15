package com.example.nammakelsa.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.nammakelsa.navigation.Screen
import com.example.nammakelsa.presentation.components.WorkerCard
import com.example.nammakelsa.presentation.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val workers by viewModel.workers.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val selectedSkill by viewModel.selectedSkill.collectAsState()
    val skills = listOf("Painting", "Plumbing", "Electrical", "Tiling", "Carpentry")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Search Workers") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.FilterList, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { viewModel.onSearchQueryChange(it) },
                placeholder = { Text("Search by skill or name...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF1E8E3E),
                    cursorColor = Color(0xFF1E8E3E)
                )
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(skills) { skill ->
                    FilterChip(
                        selected = selectedSkill == skill,
                        onClick = { viewModel.onSkillSelected(skill) },
                        label = { Text(skill) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = Color(0xFF1E8E3E),
                            selectedLabelColor = Color.White
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Distance: Within 5 km", fontSize = 12.sp, color = Color.Gray)
            Slider(
                value = 5f,
                onValueChange = {},
                valueRange = 0f..20f,
                colors = SliderDefaults.colors(thumbColor = Color(0xFF1E8E3E), activeTrackColor = Color(0xFF1E8E3E))
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "${workers.size} workers found",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(workers) { worker ->
                    WorkerCard(
                        worker = worker,
                        onClick = { navController.navigate(Screen.WorkerProfile.createRoute(worker.id)) }
                    )
                }
            }
        }
    }
}
