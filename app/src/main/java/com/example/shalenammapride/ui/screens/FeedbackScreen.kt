package com.example.shalenammapride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.shalenammapride.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedbackScreen(
    isKannada: Boolean,
    onLanguageToggle: () -> Unit,
    onLogout: () -> Unit,
    onNavigate: (String) -> Unit,
    onBack: () -> Unit
) {
    Scaffold(
        topBar = { 
            PrideTopBar(
                isKannada = isKannada, 
                onLanguageToggle = onLanguageToggle,
                onLogout = onLogout,
                onNavigate = onNavigate,
                currentRoute = "feedback"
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
                        Text(if (isKannada) "ಪ್ರತಿಕ್ರಿಯೆ ಪೆಟ್ಟಿಗೆ" else "Feedback Box", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            item {
                QuickNoteCard(isKannada = isKannada)
            }

            item {
                Text("Community Voices", fontWeight = FontWeight.Bold, fontSize = 18.sp, modifier = Modifier.fillMaxWidth().padding(top = 16.dp))
            }

            items(dummyFeedbacks) { feedback ->
                CommunityVoiceCard(feedback)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuickNoteCard(isKannada: Boolean) {
    var feedbackText by remember { mutableStateOf("") }
    var isAnonymous by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.ChatBubble, null, tint = OrangePrimary, modifier = Modifier.size(20.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isKannada) "ತ್ವರಿತ ಟಿಪ್ಪಣಿ" else "QUICK NOTE", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = Color(0xFF0F172A))
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedTextField(
                value = feedbackText,
                onValueChange = { feedbackText = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                placeholder = { 
                    Text(
                        if (isKannada) "ನಿಮ್ಮ ಅಭಿಪ್ರಾಯವನ್ನು ಇಲ್ಲಿ ಬರೆಯಿರಿ..." else "Write your feedback here...",
                        fontSize = 14.sp,
                        color = Color.Gray
                    ) 
                },
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = OrangePrimary,
                    unfocusedBorderColor = Color(0xFFF1F5F9),
                    unfocusedContainerColor = Color(0xFFF8FAFC),
                    focusedContainerColor = Color(0xFFF8FAFC)
                )
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = isAnonymous, 
                        onCheckedChange = { isAnonymous = it },
                        colors = CheckboxDefaults.colors(checkedColor = OrangePrimary)
                    )
                    Text(if (isKannada) "ಅನಾಮಧೇಯವಾಗಿ ಪೋಸ್ಟ್ ಮಾಡಿ" else "POST ANONYMOUSLY", fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                }
                IconButton(
                    onClick = { 
                        if (feedbackText.isNotBlank()) {
                            // In a real app, this would send the feedback
                            feedbackText = ""
                        }
                    }, 
                    modifier = Modifier.size(48.dp).clip(CircleShape).background(OrangeLight)
                ) {
                    Icon(Icons.AutoMirrored.Filled.Send, null, tint = OrangePrimary)
                }
            }
        }
    }
}

@Composable
fun CommunityVoiceCard(feedback: DummyFeedback) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(24.dp)) {
            Box(modifier = Modifier.size(40.dp).clip(CircleShape).background(Color(0xFFF1F5F9)), contentAlignment = Alignment.Center) {
                Icon(Icons.Default.AccountCircle, null, tint = Color.Gray)
            }
            Spacer(modifier = Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(feedback.tag, color = OrangePrimary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.Close, null, tint = Color.Red.copy(alpha = 0.4f), modifier = Modifier.size(16.dp))
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(feedback.message, fontSize = 14.sp, fontWeight = FontWeight.Medium, color = Color(0xFF1E293B))
            }
        }
    }
}

data class DummyFeedback(val message: String, val messageKn: String? = null, val tag: String)
val dummyFeedbacks = listOf(
    DummyFeedback(
        "The teachers should be very brief while teaching a topic in maths because we cannot follow sometimes",
        "ಗಣಿತದ ವಿಷಯವನ್ನು ಕಲಿಸುವಾಗ ಶಿಕ್ಷಕರು ಬಹಳ ಸಂಕ್ಷಿಪ್ತವಾಗಿರಬೇಕು ಏಕೆಂದರೆ ನಮಗೆ ಕೆಲವೊಮ್ಮೆ ಅರ್ಥವಾಗುವುದಿಲ್ಲ",
        "VERIFIED MEMBER"
    ),
    DummyFeedback(
        "Very proud of our school for maintaining such a green and clean campus.",
        "ನಮ್ಮ ಶಾಲೆಯು ಇಂತಹ ಹಸಿರು ಮತ್ತು ಸ್ವಚ್ಛವಾದ ಆವರಣವನ್ನು ಹೊಂದಿರುವುದಕ್ಕೆ ಬಹಳ ಹೆಮ್ಮೆ ಇದೆ.",
        "ANONYMOUS PARENT"
    ),
    DummyFeedback(
        "The school library has a wonderful collection. It has helped my son improve his reading habits.",
        "ಶಾಲಾ ಗ್ರಂಥಾಲಯವು ಅದ್ಭುತವಾದ ಸಂಗ್ರಹವನ್ನು ಹೊಂದಿದೆ. ಇದು ನನ್ನ ಮಗನ ಓದುವ ಹವ್ಯಾಸವನ್ನು ಸುಧಾರಿಸಲು ಸಹಾಯ ಮಾಡಿದೆ.",
        "VERIFIED MEMBER"
    ),
    DummyFeedback(
        "Meal quality has improved significantly. Thank you to the school staff.",
        "ಊಟದ ಗುಣಮಟ್ಟ ಗಮನಾರ್ಹವಾಗಿ ಸುಧಾರಿಸಿದೆ. ಶಾಲಾ ಸಿಬ್ಬಂದಿಗೆ ಧನ್ಯವಾದಗಳು.",
        "VERIFIED MEMBER"
    ),
    DummyFeedback(
        "Kindly ensure more frequent sports competitions for higher secondary students.",
        "ದಯವಿಟ್ಟು ಪ್ರೌಢಶಾಲಾ ವಿದ್ಯಾರ್ಥಿಗಳಿಗೆ ಹೆಚ್ಚಿನ ಕ್ರೀಡಾ ಸ್ಪರ್ಧೆಗಳನ್ನು ಏರ್ಪಡಿಸಿ.",
        "ANONYMOUS PARENT"
    ),
    DummyFeedback(
        "The new smart classrooms are amazing! My daughter loves the interactive learning.",
        "ಹೊಸ ಸ್ಮಾರ್ಟ್ ತರಗತಿಗಳು ಅದ್ಭುತವಾಗಿವೆ! ನನ್ನ ಮಗಳು ಸಂವಾದಾತ್ಮಕ ಕಲಿಕೆಯನ್ನು ಇಷ್ಟಪಡುತ್ತಾಳೆ.",
        "VERIFIED MEMBER"
    )
)
