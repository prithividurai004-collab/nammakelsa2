package com.example.nammakelsa.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.nammakelsa.model.Worker

@Composable
fun HomeScreen() {
    val workers = listOf(
        Worker("John Doe", "Electrician", 4.5, "2.5 km", available = true, "₹500/hr", "5 years", "Bangalore"),
        Worker("Jane Smith", "Plumber", 4.8, "3.0 km", available = true, "₹400/hr", "8 years", "Bangalore"),
        Worker("Mike Johnson", "Carpenter", 4.2, "1.2 km", available = false, "₹600/hr", "10 years", "Bangalore"),
    )

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            item {
                OutlinedTextField(
                    value = "",
                    onValueChange = {},
                    leadingIcon = {
                        Icon(Icons.Default.Search, contentDescription = null)
                    },
                    placeholder = {
                        Text("Search workers")
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(20.dp))

                Text(
                    text = "Nearby Workers",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))
            }

            items(workers) { worker ->
                WorkerCard(worker)
            }
        }
    }
}

@Composable
fun WorkerCard(worker: Worker) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.LightGray, RoundedCornerShape(12.dp))
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = worker.name,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Text(text = worker.skill)
                Text(text = "⭐ ${worker.rating}")
                Text(text = worker.distance)
            }

            Text(
                text = if (worker.available) "Available" else "Busy",
                color = if (worker.available) Color(0xFF2E7D32) else Color.Red,
            )
        }
    }
}
