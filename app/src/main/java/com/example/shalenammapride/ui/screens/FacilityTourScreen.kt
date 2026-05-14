package com.example.shalenammapride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayCircle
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
fun FacilityTourScreen(
    isKannada: Boolean,
    onLanguageToggle: () -> Unit,
    onLogout: () -> Unit,
    onNavigate: (String) -> Unit,
    onBack: () -> Unit
) {
    var showDialog by remember { mutableStateOf(false) }
    var facilityName by remember { mutableStateOf("") }
    var facilityDesc by remember { mutableStateOf("") }
    var facilitiesList by remember { mutableStateOf(dummyFacilities) }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(if (isKannada) "ಹೊಸ ಸೌಲಭ್ಯವನ್ನು ಸೇರಿಸಿ" else "Add New Facility") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = facilityName,
                        onValueChange = { facilityName = it },
                        label = { Text(if (isKannada) "ಸೌಲಭ್ಯದ ಹೆಸರು" else "Facility Name") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = facilityDesc,
                        onValueChange = { facilityDesc = it },
                        label = { Text(if (isKannada) "ವಿವರಣೆ" else "Description") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (facilityName.isNotBlank() && facilityDesc.isNotBlank()) {
                            val newFacility = DummyFacility(
                                name = facilityName,
                                description = facilityDesc,
                                imageUrl = "https://images.unsplash.com/photo-1509062522246-3755977927d7?w=800"
                            )
                            facilitiesList = listOf(newFacility) + facilitiesList
                            facilityName = ""
                            facilityDesc = ""
                            showDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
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
                currentRoute = "facility_tour"
            ) 
        },
        containerColor = BackgroundWhite
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            item {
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
                        Text(if (isKannada) "ಸೌಲಭ್ಯಗಳ ಪ್ರವಾಸ" else "Facility Tour", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            item {
                Text(if (isKannada) "ನಮ್ಮ ಶಾಲೆಯ ಮೂಲಸೌಕರ್ಯಗಳನ್ನು ಅನ್ವೇಷಿಸಿ" else "Explore our school infrastructure", color = TextLight, modifier = Modifier.fillMaxWidth())
            }

            item {
                AddFacilityCard(isKannada = isKannada, onClick = { showDialog = true })
            }

            items(facilitiesList) { facility ->
                FacilityCard(facility, isKannada = isKannada)
            }
        }
    }
}

@Composable
fun AddFacilityCard(isKannada: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        border = androidx.compose.foundation.BorderStroke(1.dp, Color.LightGray.copy(alpha = 0.5f))
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(48.dp).clip(RoundedCornerShape(8.dp)).background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Add, null, tint = Color.Gray)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(if (isKannada) "ಹೊಸ ಶಾಲಾ ಸೌಲಭ್ಯವನ್ನು ಸೇರಿಸಿ" else "ADD NEW SCHOOL FACILITY", fontWeight = FontWeight.Bold, fontSize = 12.sp, color = Color.Gray)
        }
    }
}

@Composable
fun FacilityCard(facility: DummyFacility, isKannada: Boolean) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            AsyncImage(
                model = facility.imageUrl,
                contentDescription = null,
                modifier = Modifier.fillMaxWidth().height(240.dp),
                contentScale = ContentScale.Crop
            )
            Column(modifier = Modifier.padding(24.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(if (isKannada) facility.nameKn ?: facility.name else facility.name, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(color = Color(0xFFE8F5E9), shape = RoundedCornerShape(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
                                Icon(Icons.Default.PlayCircle, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (isKannada) "ಪ್ರವಾಸ ವೀಕ್ಷಿಸಿ" else "WATCH TOUR", color = Color(0xFF4CAF50), fontSize = 10.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Icon(Icons.Default.Close, null, tint = Color.Red.copy(alpha = 0.4f), modifier = Modifier.size(20.dp))
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(if (isKannada) facility.descriptionKn ?: facility.description else facility.description, color = TextLight, fontSize = 14.sp)
            }
        }
    }
}

data class DummyFacility(val name: String, val nameKn: String? = null, val description: String, val descriptionKn: String? = null, val imageUrl: String)
val dummyFacilities = listOf(
    DummyFacility(
        "Smart Classroom", "ಸ್ಮಾರ್ಟ್ ತರಗತಿ",
        "Modern learning with interactive digital boards and multimedia and high-speed internet.", "ಸಂವಾದಾತ್ಮಕ ಡಿಜಿಟಲ್ ಬೋರ್ಡ್‌ಗಳು ಮತ್ತು ಮಲ್ಟಿಮೀಡಿಯಾ ಮತ್ತು ಹೆಚ್ಚಿನ ವೇಗದ ಇಂಟರ್ನೆಟ್‌ನೊಂದಿಗೆ ಆಧುನಿಕ ಕಲಿಕೆ.",
        "https://images.unsplash.com/photo-1509062522246-3755977927d7?w=800"
    ),
    DummyFacility(
        "Science Laboratory", "ವಿಜ್ಞಾನ ಪ್ರಯೋಗಾಲಯ",
        "Well-equipped lab for hands-on experiments in Physics, Chemistry, and Biology.", "ಭೌತಶಾಸ್ತ್ರ, ರಸಾಯನಶಾಸ್ತ್ರ ಮತ್ತು ಜೀವಶಾಸ್ತ್ರದಲ್ಲಿ ಪ್ರಾಯೋಗಿಕ ಪ್ರಯೋಗಗಳಿಗಾಗಿ ಸುಸಜ್ಜಿತ ಲ್ಯಾಬ್.",
        "https://images.unsplash.com/photo-1532094349884-543bc11b234d?w=800"
    ),
    DummyFacility(
        "School Library", "ಶಾಲಾ ಗ್ರಂಥಾಲಯ",
        "Over 2000+ books ranging from literature to science for all student grades.", "ಎಲ್ಲಾ ವಿದ್ಯಾರ್ಥಿ ದರ್ಜೆಗಳಿಗೆ ಸಾಹಿತ್ಯದಿಂದ ವಿಜ್ಞಾನದವರೆಗೆ 2000+ ಪುಸ್ತಕಗಳು.",
        "https://images.unsplash.com/photo-1521587760476-6c12a4b040da?w=800"
    ),
    DummyFacility(
        "Playground & Sports", "ಆಟದ ಮೈದಾನ ಮತ್ತು ಕ್ರೀಡೆ",
        "Large open field for Kho-Kho, Kabaddi, and Athletics with standard sports equipment.", "ಪ್ರಮಾಣಿತ ಕ್ರೀಡಾ ಸಲಕರಣೆಗಳೊಂದಿಗೆ ಖೋ-ಖೋ, ಕಬಡ್ಡಿ ಮತ್ತು ಅಥ್ಲೆಟಿಕ್ಸ್‌ಗಾಗಿ ದೊಡ್ಡ ತೆರೆದ ಮೈದಾನ.",
        "https://images.unsplash.com/photo-1526676037777-05a232554f77?w=800"
    )
)
