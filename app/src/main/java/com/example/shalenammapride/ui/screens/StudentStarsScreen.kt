package com.example.shalenammapride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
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
import coil.compose.AsyncImage
import com.example.shalenammapride.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentStarsScreen(
    isKannada: Boolean,
    onLanguageToggle: () -> Unit,
    onLogout: () -> Unit,
    onNavigate: (String) -> Unit,
    onBack: () -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var studentName by remember { mutableStateOf("") }
    var achievement by remember { mutableStateOf("") }
    var starsList by remember { mutableStateOf(dummyStars) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(if (isKannada) "ಹೊಸ ಸಾಧನೆಯನ್ನು ಸೇರಿಸಿ" else "Add New Achievement") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = studentName,
                        onValueChange = { studentName = it },
                        label = { Text(if (isKannada) "ವಿದ್ಯಾರ್ಥಿ ಹೆಸರು" else "Student Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = achievement,
                        onValueChange = { achievement = it },
                        label = { Text(if (isKannada) "ಸಾಧನೆ" else "Achievement") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (studentName.isNotBlank() && achievement.isNotBlank()) {
                            val newStar = DummyStar(
                                name = studentName,
                                achievement = "\"$achievement\"",
                                imageUrl = "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=200"
                            )
                            starsList = listOf(newStar) + starsList
                            studentName = ""
                            achievement = ""
                            showDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = BluePrimary)
                ) {
                    Text(if (isKannada) "ಸೇರಿಸಿ" else "Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text(if (isKannada) "ರದ್ದುಗೊಳಿಸಿ" else "Cancel")
                }
            }
        )
    }

    Scaffold(
        topBar = { 
            PrideTopBar(
                isKannada = isKannada, 
                onLanguageToggle = onLanguageToggle,
                onLogout = onLogout,
                onNavigate = onNavigate,
                currentRoute = "student_stars"
            ) 
        },
        containerColor = BackgroundWhite
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.size(36.dp).background(Color(0xFFF8FAFC), CircleShape)
                    ) {
                        Icon(Icons.Default.Close, null, modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(if (isKannada) "ವಿದ್ಯಾರ್ಥಿ ತಾರೆಗಳು" else "Student Stars", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showDialog = true },
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFF1F5F9)), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Add, null, tint = Color.Gray)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(if (isKannada) "ವಿದ್ಯಾರ್ಥಿ ಸಾಧನೆಯನ್ನು ಸೇರಿಸಿ" else "ADD STUDENT ACHIEVEMENT", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                itemsIndexed(starsList) { index, star ->
                    StarGridCard(star, index + 1, isKannada = isKannada)
                }
            }
        }
    }
}

@Composable
fun StarGridCard(star: DummyStar, rank: Int, isKannada: Boolean) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = if (rank % 2 == 1) Color(0xFFF0F7FF) else Color(0xFFFFF1FD))
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.size(60.dp).clip(RoundedCornerShape(12.dp)).background(Color.LightGray)) {
                        AsyncImage(model = star.imageUrl, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                        Icon(Icons.Default.Close, null, tint = Color.Red.copy(alpha = 0.4f), modifier = Modifier.size(14.dp).align(Alignment.BottomStart).padding(4.dp))
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(if (isKannada) star.nameKn ?: star.name else star.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                        Text(if (isKannada) "ವಾರದ ವಿದ್ಯಾರ್ಥಿ" else "STUDENT OF THE WEEK", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = BluePrimary)
                        Text(if (isKannada) star.achievementKn ?: star.achievement else star.achievement, fontSize = 11.sp, color = TextLight, lineHeight = 14.sp)
                    }
                }
                Surface(color = BluePrimary, shape = CircleShape) {
                    Text("#$rank", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                }
            }
        }
    }
}

data class DummyStar(val name: String, val nameKn: String? = null, val achievement: String, val achievementKn: String? = null, val imageUrl: String)
val dummyStars = listOf(
    DummyStar(
        "Deepika R.", "ದೀಪಿಕಾ ಆರ್.",
        "\"Secured 100% in Mathematics District Level Olympiad.\"", "\"ಜಿಲ್ಲಾ ಮಟ್ಟದ ಗಣಿತ ಒಲಿಂಪಿಯಾಡ್‌ನಲ್ಲಿ 100% ಅಂಕಗಳನ್ನು ಪಡೆದಿದ್ದಾರೆ.\"",
        "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=200"
    ),
    DummyStar(
        "Manjunath", "ಮಂಜುನಾಥ್",
        "\"Young Scientist Award for model on water conservation.\"", "\"ನೀರು ಉಳಿಸುವ ಮಾದರಿಗಾಗಿ ಯುವ ವಿಜ್ಞಾನಿ ಪ್ರಶಸ್ತಿ.\"",
        "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=200"
    ),
    DummyStar(
        "Sneha L.", "ಸ್ನೇಹಾ ಎಲ್.",
        "\"Winner of State level Kannada Debate competition.\"", "\"ರಾಜ್ಯ ಮಟ್ಟದ ಕನ್ನಡ ಚರ್ಚಾ ಸ್ಪರ್ಧೆಯ ವಿಜೇತರು.\"",
        "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=200"
    ),
    DummyStar(
        "Karthik G.", "ಕಾರ್ತಿಕ್ ಜಿ.",
        "\"Zonal level Kho-Kho Gold Medalist.\"", "\"ವಲಯ ಮಟ್ಟದ ಖೋ-ಖೋ ಚಿನ್ನದ ಪದಕ ವಿಜೇತರು.\"",
        "https://images.unsplash.com/photo-1500648767791-00dcc994a43e?w=200"
    )
)
