package com.example.nammakelsa.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.EventAvailable
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.example.nammakelsa.domain.model.UserRole
import com.example.nammakelsa.navigation.Screen
import com.example.nammakelsa.presentation.components.BottomNavBar
import com.example.nammakelsa.presentation.viewmodel.AuthViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: AuthViewModel = hiltViewModel()
) {
    val user by viewModel.currentUser.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                actions = {
                    IconButton(onClick = { navController.navigate(Screen.EditProfile.route) }) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit Profile")
                    }
                    IconButton(onClick = { 
                        viewModel.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }) {
                        Icon(Icons.Default.ExitToApp, contentDescription = "Logout")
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = user?.profileImage?.ifEmpty { "https://via.placeholder.com/150" },
                contentDescription = null,
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = user?.name ?: "User Name",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = user?.phone ?: "Phone Number",
                fontSize = 16.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(24.dp))

            // For prototype, show both Customer and Worker options or handle role
            if (user?.role == UserRole.WORKER) {
                WorkerProfileCard(user)
                Spacer(modifier = Modifier.height(16.dp))
                Button(
                    onClick = { navController.navigate(Screen.Availability.route) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E8E3E)),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.EventAvailable, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Manage Availability")
                }
            } else {
                CustomerProfileCard(user)
                Spacer(modifier = Modifier.height(16.dp))
                // Allow switching to worker view for prototype testing
                OutlinedButton(
                    onClick = { navController.navigate(Screen.Availability.route) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF1E8E3E))
                ) {
                    Text("Switch to Worker Mode (Prototype)")
                }
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Button(
                onClick = { /* Navigate to support or help */ },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Gray),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Help & Support")
            }
        }
    }
}

@Composable
fun WorkerProfileCard(user: com.example.nammakelsa.domain.model.User?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Worker Details", fontWeight = FontWeight.Bold, color = Color(0xFF1E8E3E))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = "Skills: ${user?.skills?.joinToString(", ") ?: "N/A"}")
            Text(text = "Experience: ${user?.experience ?: "N/A"}")
            Text(text = "Rate: ${user?.rate ?: "N/A"}")
            Text(text = "Rating: ⭐ ${user?.rating ?: "0.0"}")
        }
    }
}

@Composable
fun CustomerProfileCard(user: com.example.nammakelsa.domain.model.User?) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "Account Type", fontWeight = FontWeight.Bold)
            Text(text = "Customer", color = Color.Gray)
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = "Location", fontWeight = FontWeight.Bold)
            Text(text = user?.location ?: "Not set", color = Color.Gray)
        }
    }
}
