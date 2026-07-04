package com.example.ui.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.SportsGymnastics
import androidx.compose.material.icons.filled.SwapHoriz
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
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
fun AnalysisScreen(
    scan: ScanHistory?,
    currentGoal: String,
    language: AppLanguage,
    onGoalChanged: (String) -> Unit
) {
    val lateralDelts = scan?.lateralDelts ?: -15.0f
    val upperChest = scan?.upperChest ?: -10.0f
    val lats = scan?.lats ?: 5.0f
    val quads = scan?.quads ?: 12.0f
    val triceps = scan?.triceps ?: -5.0f

    // List of muscle data objects with dynamic translations
    val muscleList = remember(scan, language) {
        listOf(
            MuscleDeficitData(
                name = Translation.getMuscleName("Lateral Deltoids", language),
                score = lateralDelts,
                focusDays = if (language == AppLanguage.AR) "الإثنين، السبت" else "Monday, Saturday",
                recommendation = if (language == AppLanguage.AR) "تمارين الرفرفة الجانبية وزوايا التجميع المائل" else "Lateral raises and incline fly angles"
            ),
            MuscleDeficitData(
                name = Translation.getMuscleName("Upper Pectorals", language),
                score = upperChest,
                focusDays = if (language == AppLanguage.AR) "الإثنين، الجمعة" else "Monday, Friday",
                recommendation = if (language == AppLanguage.AR) "دفع دمبل مائل وتمارين تجميع الكابل" else "Incline dumbbell presses and cable flies"
            ),
            MuscleDeficitData(
                name = Translation.getMuscleName("Triceps Long-Head", language),
                score = triceps,
                focusDays = if (language == AppLanguage.AR) "الإثنين، السبت" else "Monday, Saturday",
                recommendation = if (language == AppLanguage.AR) "تبادل حبل خلف الرأس وترايسبس بار زجزاج" else "Overhead cable extensions and skullcrushers"
            ),
            MuscleDeficitData(
                name = Translation.getMuscleName("Latissimus Dorsi", language),
                score = lats,
                focusDays = if (language == AppLanguage.AR) "الثلاثاء" else "Tuesday",
                recommendation = if (language == AppLanguage.AR) "سحب واسع لأسفل (متطورة: حجم مثالي)" else "Wide grip pulldowns (Developed: Optimal Volume)"
            ),
            MuscleDeficitData(
                name = Translation.getMuscleName("Quadriceps", language),
                score = quads,
                focusDays = if (language == AppLanguage.AR) "الأربعاء" else "Wednesday",
                recommendation = if (language == AppLanguage.AR) "سكوات بالبار وأرجل أمامية (متطورة: حجم مثالي)" else "Barbell squats and leg extensions (Developed: Optimal Volume)"
            )
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Title Header
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = Translation.getString("biometrics_header", language),
                color = TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Text(
                text = Translation.getString("biometrics_subtitle", language),
                color = TextSecondary,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Large 3D Heatmap Section with rotation instruction
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .background(DarkSurface)
                .border(width = 1.dp, color = BorderColor)
        ) {
            ThreeDHeatmap(
                modifier = Modifier.fillMaxSize(),
                lateralDeltsDeficit = lateralDelts,
                upperChestDeficit = upperChest,
                latsDev = lats,
                quadsDev = quads,
                tricepsDeficit = triceps,
                isZoomed = true
            )

            // Dynamic rotation text instructions
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(12.dp)
                    .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(12.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Icon(imageVector = Icons.Default.SwapHoriz, contentDescription = "Rotate", tint = ElectricBlue, modifier = Modifier.size(14.dp))
                    Text(
                        text = Translation.getString("drag_to_rotate", language),
                        color = ElectricBlue,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                }
            }
        }

        // Main content list
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Target Goal Segmented Selector
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, BorderColor, RoundedCornerShape(12.dp)),
                    colors = CardDefaults.cardColors(containerColor = DarkSurface)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = Translation.getString("physique_goal", language),
                            color = TextPrimary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color.Black.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                                .padding(4.dp)
                        ) {
                            // Bulking Option
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (currentGoal == "BULKING") EmeraldGreen else Color.Transparent)
                                    .clickable { onGoalChanged("BULKING") }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = Translation.getString("bulking_phase_btn", language),
                                    color = if (currentGoal == "BULKING") Color.Black else TextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            // Cutting Option
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (currentGoal == "CUTTING") ElectricBlue else Color.Transparent)
                                    .clickable { onGoalChanged("CUTTING") }
                                    .padding(vertical = 10.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = Translation.getString("cutting_phase_btn", language),
                                    color = if (currentGoal == "CUTTING") Color.Black else TextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Muscle Deficits Header
            item {
                Text(
                    text = Translation.getString("isolated_stats_header", language),
                    color = TextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }

            // Deficits breakdown list items
            items(muscleList) { muscle ->
                MuscleStatsItem(data = muscle, language = language)
            }
        }
    }
}

data class MuscleDeficitData(
    val name: String,
    val score: Float,
    val focusDays: String,
    val recommendation: String
)

@Composable
fun MuscleStatsItem(data: MuscleDeficitData, language: AppLanguage) {
    val isDeficit = data.score < 0
    val color = if (isDeficit) CyberOrange else EmeraldGreen

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, BorderColor.copy(alpha = 0.6f), RoundedCornerShape(12.dp)),
        colors = CardDefaults.cardColors(containerColor = DarkCard)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = data.name.uppercase(),
                    color = TextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.SansSerif
                )

                // High-contrast deficit percentage pill
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(4.dp))
                        .background(color.copy(alpha = 0.12f))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    val scoreText = if (language == AppLanguage.AR) {
                        val absScore = Math.abs(data.score).toInt()
                        if (isDeficit) "عجز -$absScore٪" else "متطورة +$absScore٪"
                    } else {
                        if (isDeficit) "${data.score}% DEFICIT" else "+${data.score}% DEVELOPED"
                    }
                    Text(
                        text = scoreText,
                        color = color,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Progress bar
            LinearProgressIndicator(
                progress = { ((data.score + 25f) / 50f).coerceIn(0f, 1f) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(3.dp)),
                color = color,
                trackColor = Color.Black.copy(alpha = 0.4f)
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Focus and Recommendation text
            Row(
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Recommendation icon",
                    tint = ElectricBlue,
                    modifier = Modifier
                        .size(14.dp)
                        .padding(top = 1.dp)
                )
                Column {
                    Text(
                        text = Translation.getString("workout_integration", language) + data.focusDays,
                        color = TextPrimary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Text(
                        text = Translation.getString("routine_label", language) + data.recommendation,
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}
