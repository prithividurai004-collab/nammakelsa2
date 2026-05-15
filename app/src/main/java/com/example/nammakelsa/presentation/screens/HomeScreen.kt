package com.example.nammakelsa.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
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
import com.example.nammakelsa.presentation.components.BottomNavBar
import com.example.nammakelsa.presentation.components.WorkerCard
import com.example.nammakelsa.presentation.viewmodel.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val workers by viewModel.workers.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text("Namma-Kelsa", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                        Text("Local Skills. Local Jobs.", fontSize = 12.sp)
                    }
                },
                actions = {
                    IconButton(onClick = {}) {
                        Icon(Icons.Default.Notifications, contentDescription = null)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E8E3E),
                    titleContentColor = Color.White,
                    actionIconContentColor = Color.White
                )
            )
        },
        bottomBar = {
            BottomNavBar(navController = navController)
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { viewModel.onSearchQueryChange(it) },
                    placeholder = { Text("Search for skills or workers...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    modifier = Modifier.fillMaxWidth().clickable { navController.navigate(Screen.Search.route) },
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = Color(0xFF1E8E3E),
                        cursorColor = Color(0xFF1E8E3E)
                    ),
                    enabled = false // Disable direct editing on home to jump to search screen
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Popular Skills",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                val skills = listOf("Painting", "Plumbing", "Electrical", "Tiling", "Carpentry", "Gardening")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(skills) { skill ->
                        SkillItem(skill)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "Nearby Workers",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                    TextButton(onClick = { navController.navigate(Screen.Search.route) }) {
                        Text("See all", color = Color(0xFF1E8E3E))
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }

            if (isLoading) {
                item {
                    Box(modifier = Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color(0xFF1E8E3E))
                    }
                }
            } else {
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

@Composable
fun SkillItem(skill: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(80.dp)
    ) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color(0xFFF1F8E9), RoundedCornerShape(12.dp)),
            contentAlignment = Alignment.Center
        ) {
            // Placeholder for icon
            Text(text = skill.first().toString(), fontSize = 24.sp, color = Color(0xFF1E8E3E))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = skill, fontSize = 12.sp, color = Color.Black)
    }
}
