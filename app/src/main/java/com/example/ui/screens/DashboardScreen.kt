package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Whatshot
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ScanHistory
import com.example.ui.components.ThreeDHeatmap
import com.example.ui.theme.*
import com.example.ui.translation.AppLanguage
import com.example.ui.translation.Translation

@Composable
fun DashboardScreen(
    scan: ScanHistory?,
    language: AppLanguage,
    onLanguageToggle: (AppLanguage) -> Unit,
    onNavigateToScan: () -> Unit,
    onNavigateToAnalysis: () -> Unit,
    onNavigateToTraining: () -> Unit,
    onNavigateToNutrition: () -> Unit
) {
    val lateralDelts = scan?.lateralDelts ?: -15.0f
    val upperChest = scan?.upperChest ?: -10.0f
    val lats = scan?.lats ?: 5.0f
    val quads = scan?.quads ?: 12.0f
    val triceps = scan?.triceps ?: -5.0f
    val goal = scan?.goal ?: "BULKING"

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        // Premium App Brand Header with Language Switcher
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = Translation.getString("app_name", language),
                    color = TextPrimary,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily.SansSerif,
                    letterSpacing = 1.sp
                )
                Text(
                    text = Translation.getString("tagline", language).uppercase(),
                    color = ElectricBlue,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }

            // Language Selector Toggle Row
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.testTag("language_toggle_row")
            ) {
                listOf(AppLanguage.AR to "عربي", AppLanguage.EN to "EN").forEach { (lang, label) ->
                    val isSelected = language == lang
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(if (isSelected) ElectricBlue else DarkCard)
                            .clickable { onLanguageToggle(lang) }
                            .padding(horizontal = 10.dp, vertical = 6.dp)
                            .border(1.dp, if (isSelected) Color.Transparent else BorderColor, RoundedCornerShape(8.dp))
                            .testTag("lang_toggle_${lang.name.lowercase()}")
                    ) {
                        Text(
                            text = label,
                            color = if (isSelected) Color.Black else TextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Small Goal Indicator Pill
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(if (goal == "BULKING") EmeraldGreen.copy(alpha = 0.15f) else ElectricBlue.copy(alpha = 0.15f))
                    .border(
                        width = 1.dp,
                        color = if (goal == "BULKING") EmeraldGreen else ElectricBlue,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Text(
                    text = if (goal == "BULKING") {
                        Translation.getString("bulk_phase", language).uppercase()
                    } else {
                        Translation.getString("cutting_phase", language).uppercase()
                    },
                    color = if (goal == "BULKING") EmeraldGreen else ElectricBlue,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Heatmap Card with live rotation hint
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .border(1.dp, BorderColor, RoundedCornerShape(16.dp))
                .clickable { onNavigateToAnalysis() },
            colors = CardDefaults.cardColors(containerColor = DarkSurface),
            shape = RoundedCornerShape(16.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Interactive 3D Model Render
                ThreeDHeatmap(
                    modifier = Modifier.fillMaxSize(),
                    lateralDeltsDeficit = lateralDelts,
                    upperChestDeficit = upperChest,
                    latsDev = lats,
                    quadsDev = quads,
                    tricepsDeficit = triceps
                )

                // Deficit / Volume Annotations Overlay
                Column(
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(16.dp)
                ) {
                    Text(
                        text = Translation.getString("avatar_title", language),
                        color = TextPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = Translation.getString("avatar_desc", language),
                        color = TextSecondary,
                        fontSize = 10.sp
                    )
                }

                // Callouts Overlay (Deficit Tags)
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    AnnotationPill(label = Translation.getString("delt_deficit", language), isDeficit = lateralDelts < 0)
                    AnnotationPill(label = Translation.getString("chest_deficit", language), isDeficit = upperChest < 0)
                    AnnotationPill(label = Translation.getString("quad_dev", language), isDeficit = quads < 0)
                }

                // Expand analysis hint button
                IconButton(
                    onClick = { onNavigateToAnalysis() },
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp)
                        .background(Color.Black.copy(alpha = 0.5f), RoundedCornerShape(50))
                ) {
                    Icon(
                        imageVector = Icons.Default.ChevronRight,
                        contentDescription = "Expand analysis",
                        tint = ElectricBlue
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Muscle Optimization Status Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, BorderColor, RoundedCornerShape(16.dp)),
            colors = CardDefaults.cardColors(containerColor = DarkCard)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .background(CyberOrange.copy(alpha = 0.15f), RoundedCornerShape(50))
                        .border(1.dp, CyberOrange, RoundedCornerShape(50)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Whatshot,
                        contentDescription = "Deficit found",
                        tint = CyberOrange,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = Translation.getString("lagging_muscles_title", language),
                        color = TextPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = Translation.getString("lagging_muscles_desc", language),
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Prominent Call To Action button
        Button(
            onClick = { onNavigateToScan() },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .testTag("scan_now_button"),
            colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(ElectricBlue, EmeraldGreen)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Camera icon",
                        tint = Color.Black,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = Translation.getString("scan_now", language),
                        color = Color.Black,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
fun AnnotationPill(label: String, isDeficit: Boolean) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(if (isDeficit) CyberOrange.copy(alpha = 0.12f) else EmeraldGreen.copy(alpha = 0.12f))
            .border(
                width = 1.dp,
                color = if (isDeficit) CyberOrange.copy(alpha = 0.6f) else EmeraldGreen.copy(alpha = 0.6f),
                shape = RoundedCornerShape(6.dp)
            )
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .background(if (isDeficit) CyberOrange else EmeraldGreen, RoundedCornerShape(50))
            )
            Text(
                text = label.uppercase(),
                color = if (isDeficit) CyberOrange else EmeraldGreen,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
        }
    }
}
