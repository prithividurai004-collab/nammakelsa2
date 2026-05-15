package com.example.nammakelsa.presentation.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Message
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import com.example.nammakelsa.navigation.Screen
import com.example.nammakelsa.presentation.viewmodel.WorkerProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WorkerProfileScreen(
    navController: NavController,
    viewModel: WorkerProfileViewModel = hiltViewModel()
) {
    val worker by viewModel.worker.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val bookingSuccess by viewModel.bookingSuccess.collectAsState()

    var selectedDate by remember { mutableStateOf("Oct 24, 2023") }
    var selectedSlot by remember { mutableStateOf("") }

    val timeSlots = listOf("09:00 AM", "11:00 AM", "02:00 PM", "04:00 PM")

    LaunchedEffect(bookingSuccess) {
        if (bookingSuccess) {
            navController.navigate(Screen.Booking.route) {
                popUpTo(Screen.WorkerProfile.route) { inclusive = true }
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Worker Profile") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    }
                }
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = Color(0xFF1E8E3E))
            }
        } else if (worker != null) {
            val w = worker!!
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    AsyncImage(
                        model = w.profileImage.ifEmpty { "https://via.placeholder.com/150" },
                        contentDescription = null,
                        modifier = Modifier
                            .size(100.dp)
                            .clip(CircleShape),
                        contentScale = ContentScale.Crop
                    )
                    Spacer(modifier = Modifier.width(24.dp))
                    Column {
                        Text(text = w.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Text(text = w.skills.joinToString(", "), fontSize = 16.sp, color = Color.Gray)
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "⭐ ${w.rating}", fontWeight = FontWeight.Bold)
                            Text(text = " (${w.reviewsCount} reviews)", color = Color.Gray, fontSize = 12.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    InfoCard("Daily Rate", w.rate)
                    InfoCard("Experience", w.experience)
                    InfoCard("Location", w.location)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(text = "About", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text(text = w.about.ifEmpty { "No description provided." }, fontSize = 14.sp, color = Color.DarkGray)

                Spacer(modifier = Modifier.height(24.dp))

                Text(text = "Select Date", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    DateItem("Oct 24", "Tue", selectedDate == "Oct 24, 2023") { selectedDate = "Oct 24, 2023" }
                    DateItem("Oct 25", "Wed", selectedDate == "Oct 25, 2023") { selectedDate = "Oct 25, 2023" }
                    DateItem("Oct 26", "Thu", selectedDate == "Oct 26, 2023") { selectedDate = "Oct 26, 2023" }
                    DateItem("Oct 27", "Fri", selectedDate == "Oct 27, 2023") { selectedDate = "Oct 27, 2023" }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(text = "Available Slots", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                
                // Using a simple wrapped Row logic or just a horizontal scrollable row for slots
                Row(
                    modifier = Modifier.horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    timeSlots.forEach { slot ->
                        SlotChip(
                            slot = slot,
                            isSelected = selectedSlot == slot,
                            onClick = { selectedSlot = slot }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    OutlinedButton(
                        onClick = {},
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF1E8E3E))
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Message, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Message")
                    }
                    Button(
                        onClick = {
                            if (selectedSlot.isNotEmpty()) {
                                viewModel.bookWorker(selectedDate, selectedSlot)
                            }
                        },
                        enabled = selectedSlot.isNotEmpty(),
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E8E3E)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Book Now")
                    }
                }
            }
        }
    }
}

@Composable
fun DateItem(date: String, day: String, isSelected: Boolean, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .width(70.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) Color(0xFF1E8E3E) else Color(0xFFF5F5F5)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = day, fontSize = 12.sp, color = if (isSelected) Color.White else Color.Gray)
            Text(text = date, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = if (isSelected) Color.White else Color.Black)
        }
    }
}

@Composable
fun SlotChip(slot: String, isSelected: Boolean, onClick: () -> Unit) {
    FilterChip(
        selected = isSelected,
        onClick = onClick,
        label = { Text(slot) },
        leadingIcon = if (isSelected) {
            { Icon(Icons.Default.CheckCircle, contentDescription = null, modifier = Modifier.size(18.dp)) }
        } else null,
        colors = FilterChipDefaults.filterChipColors(
            selectedContainerColor = Color(0xFF1E8E3E),
            selectedLabelColor = Color.White,
            selectedLeadingIconColor = Color.White
        )
    )
}

@Composable
fun InfoCard(label: String, value: String) {
    Card(
        modifier = Modifier.width(100.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF1F8E9))
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = label, fontSize = 10.sp, color = Color.Gray)
            Text(text = value, fontSize = 12.sp, fontWeight = FontWeight.Bold, color = Color.Black)
        }
    }
}
