package com.example.shalenammapride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.*
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.shalenammapride.ui.theme.*

@Composable
fun DashboardScreen(
    isKannada: Boolean,
    onLanguageToggle: () -> Unit,
    onLogout: () -> Unit,
    onNavigate: (String) -> Unit
) {
    Scaffold(
        topBar = { 
            PrideTopBar(
                isKannada = isKannada, 
                onLanguageToggle = onLanguageToggle,
                onLogout = onLogout,
                onNavigate = onNavigate,
                currentRoute = "dashboard"
            ) 
        },
        containerColor = BackgroundWhite
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(28.dp)
        ) {
            // Hero Section
            WelcomeHeader(isKannada = isKannada)

            // Primary Feature Card
            NutritionCard(
                isKannada = isKannada,
                onClick = { onNavigate("daily_meal") }
            )

            // Secondary Section Header
            SectionHeader(
                title = if (isKannada) "ಶಾಲೆಯ ಮುಖ್ಯಾಂಶಗಳು" else "School Highlights",
                onViewAll = null
            )

            // Highlights Grid
            Row(
                modifier = Modifier.fillMaxWidth(), 
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                StudentStarsPreviewCard(
                    modifier = Modifier.weight(1f),
                    isKannada = isKannada,
                    onClick = { onNavigate("student_stars") }
                )
                FacilityTourPreviewCard(
                    modifier = Modifier.weight(1f),
                    isKannada = isKannada,
                    onClick = { onNavigate("facility_tour") }
                )
            }

            // Communication Section
            FeedbackPreviewCard(
                isKannada = isKannada,
                onClick = { onNavigate("feedback") }
            )

            // Community Banner
            ParentCommunityBanner(isKannada = isKannada)
            
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
fun SectionHeader(title: String, onViewAll: (() -> Unit)? = null) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        if (onViewAll != null) {
            Text(
                text = "View All",
                fontSize = 14.sp,
                color = OrangePrimary,
                fontWeight = FontWeight.Medium,
                modifier = Modifier.clickable { onViewAll() }
            )
        }
    }
}

@Composable
fun WelcomeHeader(isKannada: Boolean) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = if (isKannada) "ನಮಸ್ಕಾರ!" else "Namaste!",
            fontSize = 16.sp,
            color = OrangePrimary,
            fontWeight = FontWeight.Bold,
            letterSpacing = 1.sp
        )
        Text(
            text = if (isKannada) "ಶಾಲೆ-ನಮ್ಮ ಹೆಮ್ಮೆ ಗೆ ಸ್ವಾಗತ" else "Welcome to Shale-Namma Pride",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.Black,
            lineHeight = 32.sp
        )
        Text(
            text = if (isKannada) "ಸರ್ಕಾರಿ ಪ್ರಾಥಮಿಕ ಶಾಲೆ, ಕರ್ನಾಟಕ" else "Govt. Primary School, Karnataka",
            fontSize = 14.sp,
            color = TextLight,
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
fun PrideTopBar(
    isKannada: Boolean, 
    onLanguageToggle: () -> Unit, 
    onLogout: () -> Unit,
    onNavigate: (String) -> Unit,
    currentRoute: String
) {
    Surface(
        shadowElevation = 0.dp,
        color = Color.Transparent
    ) {
        Row(
            modifier = Modifier
                .statusBarsPadding()
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Compact Logo
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(OrangePrimary)
                    .clickable { onNavigate("dashboard") },
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.School, null, tint = Color.White, modifier = Modifier.size(24.dp))
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Refined Pill Nav
            Row(
                modifier = Modifier
                    .weight(1f)
                    .clip(CircleShape)
                    .background(Color.White)
                    .border(1.dp, Color(0xFFE2E8F0), CircleShape)
                    .padding(horizontal = 4.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                PillNavItem(
                    icon = Icons.Default.Home,
                    isSelected = currentRoute == "dashboard",
                    onClick = { onNavigate("dashboard") }
                )
                PillNavItem(
                    icon = Icons.Default.RestaurantMenu,
                    isSelected = currentRoute == "daily_meal",
                    onClick = { onNavigate("daily_meal") }
                )
                PillNavItem(
                    icon = Icons.Default.Apartment,
                    isSelected = currentRoute == "facility_tour",
                    onClick = { onNavigate("facility_tour") }
                )
                PillNavItem(
                    icon = Icons.Default.StarOutline,
                    isSelected = currentRoute == "student_stars",
                    onClick = { onNavigate("student_stars") }
                )
                PillNavItem(
                    icon = Icons.Default.ChatBubbleOutline,
                    isSelected = currentRoute == "feedback",
                    label = if (isKannada) "ಪ್ರತಿಕ್ರಿಯೆ" else "FEEDBACK",
                    onClick = { onNavigate("feedback") }
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            // Action Buttons
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onLanguageToggle,
                    modifier = Modifier
                        .size(40.dp)
                        .background(if (isKannada) OrangePrimary.copy(alpha = 0.1f) else Color.White, CircleShape)
                        .border(1.dp, if (isKannada) OrangePrimary else Color(0xFFE2E8F0), CircleShape)
                ) {
                    Text(
                        if (isKannada) "ಕ" else "En", 
                        color = if (isKannada) OrangePrimary else Color.Gray,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp
                    )
                }
                
                Spacer(modifier = Modifier.width(8.dp))
                
                IconButton(
                    onClick = onLogout,
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White, CircleShape)
                        .border(1.dp, Color(0xFFE2E8F0), CircleShape)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.Logout, 
                        null, 
                        tint = Color.Red.copy(alpha = 0.7f), 
                        modifier = Modifier.size(20.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun PillNavItem(
    icon: ImageVector,
    isSelected: Boolean,
    label: String? = null,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .height(36.dp)
            .let { if (label != null && isSelected) it.wrapContentWidth() else it.width(36.dp) }
            .clip(CircleShape)
            .background(if (isSelected) OrangePrimary else Color.Transparent)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Row(
            modifier = Modifier.padding(horizontal = if (label != null && isSelected) 12.dp else 0.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isSelected) Color.White else Color.Gray.copy(alpha = 0.6f),
                modifier = Modifier.size(20.dp)
            )
            if (label != null && isSelected) {
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = label,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
    }
}

@Composable
fun NutritionCard(modifier: Modifier = Modifier, isKannada: Boolean, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier.fillMaxWidth().clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    color = Color(0xFFFFF8E1),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)) {
                        Icon(Icons.Default.Restaurant, null, tint = Color(0xFFFFB300), modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (isKannada) "ಇಂದಿನ ಪೌಷ್ಟಿಕಾಂಶ" else "TODAY'S NUTRITION", 
                            fontSize = 10.sp, 
                            fontWeight = FontWeight.Bold, 
                            color = Color(0xFFFFB300)
                        )
                    }
                }
                Text("May 03, 2026", color = TextLight, fontSize = 12.sp, fontWeight = FontWeight.Medium)
            }
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1589302168068-964664d93dc0?w=600",
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = if (isKannada) "ತರಕಾರಿ ಉಪ್ಪಿಟ್ಟು ಮತ್ತು ಚಟ್ನಿ" else "Vegetable Upma & Chutney", 
                fontWeight = FontWeight.Bold, 
                fontSize = 20.sp,
                color = Color.Black
            )
            Text(
                text = if (isKannada) "ಸ್ಥಳೀಯ ಕಾಲೋಚಿತ ತರಕಾರಿಗಳ ಪೌಷ್ಟಿಕ ಮಿಶ್ರಣ." else "Nutritious mix of local seasonal vegetables and grains.", 
                color = TextLight, 
                fontSize = 14.sp,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}

@Composable
fun StudentStarsPreviewCard(modifier: Modifier = Modifier, isKannada: Boolean, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = modifier.border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(28.dp)).clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFFF3E0)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Star, null, tint = Color(0xFFFF9800), modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (isKannada) "ವಿದ್ಯಾರ್ಥಿ ತಾರೆಗಳು" else "Student Stars", 
                fontWeight = FontWeight.Bold, 
                fontSize = 16.sp
            )
            Text(
                text = if (isKannada) "ಸಾಧಕರನ್ನು ನೋಡಿ" else "View Achievers", 
                color = TextLight, 
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Row(horizontalArrangement = Arrangement.spacedBy((-8).dp)) {
                val studentImages = listOf(
                    "https://images.unsplash.com/photo-1494790108377-be9c29b29330?w=100",
                    "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?w=100",
                    "https://images.unsplash.com/photo-1438761681033-6461ffad8d80?w=100"
                )
                studentImages.forEach { imageUrl ->
                    AsyncImage(
                        model = imageUrl,
                        contentDescription = null,
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .border(2.dp, Color.White, CircleShape),
                        contentScale = ContentScale.Crop
                    )
                }
            }
        }
    }
}

@Composable
fun FacilityTourPreviewCard(modifier: Modifier = Modifier, isKannada: Boolean, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = modifier.border(1.dp, Color(0xFFF1F5F9), RoundedCornerShape(28.dp)).clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFE8F5E9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Apartment, null, tint = Color(0xFF4CAF50), modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (isKannada) "ಸೌಲಭ್ಯಗಳು" else "Facilities", 
                fontWeight = FontWeight.Bold, 
                fontSize = 16.sp
            )
            Text(
                text = if (isKannada) "ಕ್ಯಾಂಪಸ್ ವೀಕ್ಷಿಸಿ" else "Explore Campus", 
                color = TextLight, 
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(16.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFF1F5F9))
            ) {
                AsyncImage(
                    model = "https://images.unsplash.com/photo-1509062522246-3755977927d7?w=400",
                    contentDescription = null,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        if (isKannada) "ಸ್ಮಾರ್ಟ್ ಕ್ಲಾಸ್" else "Smart Class", 
                        fontSize = 10.sp, 
                        color = Color.White, 
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun FeedbackPreviewCard(isKannada: Boolean, onClick: () -> Unit) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
        modifier = Modifier
            .fillMaxWidth()
            .shadow(12.dp, RoundedCornerShape(28.dp), spotColor = Color(0xFF0F172A).copy(alpha = 0.5f))
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier.padding(24.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.1f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.ChatBubbleOutline, null, tint = OrangePrimary)
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = if (isKannada) "ಪ್ರತಿಕ್ರಿಯೆ ಹಂಚಿಕೊಳ್ಳಿ" else "Share Feedback", 
                    color = Color.White, 
                    fontWeight = FontWeight.Bold, 
                    fontSize = 18.sp
                )
                Text(
                    text = if (isKannada) "ನಿಮ್ಮ ಶಾಲೆಯನ್ನು ಬೆಳೆಸಲು ಸಹಾಯ ಮಾಡಿ" else "Help us improve your school", 
                    color = Color.White.copy(alpha = 0.6f), 
                    fontSize = 12.sp
                )
            }
            
            Icon(
                Icons.AutoMirrored.Filled.ArrowForwardIos, 
                null, 
                tint = Color.White.copy(alpha = 0.4f), 
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

@Composable
fun ParentCommunityBanner(isKannada: Boolean) {
    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(28.dp))
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                Row {
                    val communityImages = listOf(
                        "https://images.unsplash.com/photo-1544005313-94ddf0286df2?w=100",
                        "https://images.unsplash.com/photo-1506794778202-cad84cf45f1d?w=100",
                        "https://images.unsplash.com/photo-1527980965255-d3b416303d12?w=100"
                    )
                    communityImages.forEachIndexed { index, imageUrl ->
                        AsyncImage(
                            model = imageUrl,
                            contentDescription = null,
                            modifier = Modifier
                                .size(36.dp)
                                .clip(CircleShape)
                                .border(2.dp, Color.White, CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        if (index < 2) Spacer(modifier = Modifier.width((-12).dp))
                    }
                }
            }
            
            Spacer(modifier = Modifier.width(20.dp))
            
            Column {
                Text(
                    text = if (isKannada) "ಪೋಷಕ ಸಮುದಾಯ" else "Parent Community", 
                    fontWeight = FontWeight.Bold, 
                    fontSize = 15.sp,
                    color = Color.Black
                )
                Text(
                    text = if (isKannada) "ಒಟ್ಟಾಗಿ ನಂಬಿಕೆಯನ್ನು ಬೆಳೆಸೋಣ" else "Growing trust together", 
                    fontSize = 12.sp, 
                    color = TextLight
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Surface(
                color = Color(0xFFE8F5E9),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    if (isKannada) "ನೇರ" else "LIVE", 
                    color = Color(0xFF2E7D32), 
                    fontSize = 10.sp, 
                    fontWeight = FontWeight.ExtraBold,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 400)
@Composable
fun DashboardScreenPreview() {
    ShaleNammaPrideTheme {
        DashboardScreen(isKannada = false, onLanguageToggle = {}, onLogout = {}, onNavigate = {})
    }
}
