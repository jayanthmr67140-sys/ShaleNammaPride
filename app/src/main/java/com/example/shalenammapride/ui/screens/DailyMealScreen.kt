package com.example.shalenammapride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CameraAlt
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
fun DailyMealScreen(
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
                currentRoute = "daily_meal"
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
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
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
                        Text(if (isKannada) "ದೈನಂದಿನ ಊಟ" else "Daily Meal", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }

            item {
                UploadMealCard(isKannada = isKannada)
            }

            items(dummyMeals) { meal ->
                MealHistoryCard(meal, isKannada = isKannada)
            }
        }
    }
}

@Composable
fun UploadMealCard(isKannada: Boolean) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth().border(2.dp, OrangeLight, RoundedCornerShape(24.dp))
    ) {
        Column(
            modifier = Modifier.padding(32.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(64.dp).clip(CircleShape).background(OrangePrimary),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.CameraAlt, null, tint = Color.White, modifier = Modifier.size(32.dp))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(if (isKannada) "ದಿನಕ್ಕೆ ಒಂದು ಬಾರಿ ಮಾತ್ರ ಊಟದ ವಿವರ ನವೀಕರಿಸಲು ಅವಕಾಶವಿದೆ" else "Only one meal update allowed per day", color = Color(0xFF856404), fontSize = 14.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = OrangePrimary),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.height(48.dp).padding(horizontal = 32.dp)
            ) {
                Text(if (isKannada) "ಇಂದಿನ ಊಟವನ್ನು ಅಪ್‌ಲೋಡ್ ಮಾಡಿ" else "Upload Today's Meal", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
fun MealHistoryCard(meal: DummyMeal, isKannada: Boolean) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(modifier = Modifier.fillMaxWidth().height(IntrinsicSize.Min)) {
            if (meal.imageUrl != null) {
                AsyncImage(
                    model = meal.imageUrl,
                    contentDescription = null,
                    modifier = Modifier.width(160.dp).fillMaxHeight(),
                    contentScale = ContentScale.Crop
                )
            }
            Column(modifier = Modifier.padding(24.dp).weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(color = OrangeLight, shape = RoundedCornerShape(8.dp)) {
                        Text(meal.date, color = OrangePrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Icon(Icons.Default.Close, null, tint = Color.Red.copy(alpha = 0.5f), modifier = Modifier.size(16.dp))
                }
                Spacer(modifier = Modifier.height(12.dp))
                Text(if (isKannada) meal.menuKn ?: meal.menu else meal.menu, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                Text(if (isKannada) "ಶಾಲಾ ಪ್ರಾಧಿಕಾರದಿಂದ ದಾಖಲಿಸಲ್ಪಟ್ಟ ದೈನಂದಿನ ಪೌಷ್ಟಿಕಾಂಶದ ವಿವರ." else "Daily nutritional intake recorded by School Authority.", color = TextLight, fontSize = 12.sp)
            }
        }
    }
}

data class DummyMeal(val date: String, val menu: String, val menuKn: String? = null, val imageUrl: String? = null)
val dummyMeals = listOf(
    DummyMeal("2026-05-03", "Vegetable Upma (Khara Bath) with Coconut Chutney", "ತರಕಾರಿ ಉಪ್ಪಿಟ್ಟು (ಖಾರಾ ಬಾತ್) ತೆಂಗಿನಕಾಯಿ ಚಟ್ನಿಯೊಂದಿಗೆ", "https://images.unsplash.com/photo-1589302168068-964664d93dc0?w=400"),
    DummyMeal("2026-05-02", "Rice + Sambar + Fresh Curd", "ಅನ್ನ + ಸಾಂಬಾರ್ + ತಾಜಾ ಮೊಸರು", "https://images.unsplash.com/photo-1546069901-ba9599a7e63c?w=400"),
    DummyMeal("2026-05-01", "Millet Pongal + Coconut Chutney", "ಸಿರಿಧಾನ್ಯದ ಪೊಂಗಲ್ + ತೆಂಗಿನಕಾಯಿ ಚಟ್ನಿ", "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400"),
    DummyMeal("2026-04-30", "Rice + Leafy Green Dal + Boiled Egg", "ಅನ್ನ + ಸೊಪ್ಪಿನ ಬೇಳೆ ಸಾರು + ಬೇಯಿಸಿದ ಮೊಟ್ಟೆ", "https://images.unsplash.com/photo-1604908176997-125f25cc6f3d?w=400"),
    DummyMeal("2026-04-29", "Bisibelebath with Boondi", "ಬಿಸಿಬೇಳೆಬಾತ್ ಮತ್ತು ಬೂಂದಿ", "https://images.unsplash.com/photo-1601050633647-81a34d19c33d?w=400"),
    DummyMeal("2026-04-28", "Wheat Chapati with Mix Veg Curry", "ಗೋಧಿ ಚಪಾತಿ ಮತ್ತು ಮಿಶ್ರ ತರಕಾರಿ ಪಲ್ಯ", "https://images.unsplash.com/photo-1610192244261-3f33de3f55e4?w=400")
)
