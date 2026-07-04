package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.RestaurantMenu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.*
import com.example.ui.translation.AppLanguage
import com.example.ui.translation.Translation

@Composable
fun NutritionScreen(
    currentGoal: String,
    language: AppLanguage
) {
    // Macro Tracking state (starts with some default logs, user can add to it!)
    var proteinCurrent by remember { mutableStateOf(110f) }
    var carbsCurrent by remember { mutableStateOf(160f) }
    var fatsCurrent by remember { mutableStateOf(50f) }

    // Target values change based on Bulk vs Cut
    val proteinTarget = if (currentGoal == "BULKING") 190f else 170f
    val carbsTarget = if (currentGoal == "BULKING") 350f else 180f
    val fatsTarget = if (currentGoal == "BULKING") 85f else 60f

    // Calculations
    val caloriesCurrent = (proteinCurrent * 4 + carbsCurrent * 4 + fatsCurrent * 9).toInt()
    val caloriesTarget = (proteinTarget * 4 + carbsTarget * 4 + fatsTarget * 9).toInt()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
            .verticalScroll(rememberScrollState())
            .padding(bottom = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Screen Header
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = Translation.getString("nutrition_header", language),
                color = TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Text(
                text = Translation.getString("nutrition_subtitle", language),
                color = TextSecondary,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 1. Goal Status: Clearly display current Phase
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .border(1.dp, BorderColor, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = DarkSurface)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = Translation.getString("metabolic_phase", language),
                        color = TextSecondary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Text(
                        text = if (currentGoal == "BULKING") {
                            Translation.getString("bulk_phase", language)
                        } else {
                            Translation.getString("cutting_phase", language)
                        },
                        color = if (currentGoal == "BULKING") EmeraldGreen else ElectricBlue,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color.Black.copy(alpha = 0.3f))
                        .padding(horizontal = 10.dp, vertical = 6.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Calorie target",
                            tint = CyberOrange,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = if (language == AppLanguage.AR) {
                                "$caloriesCurrent / $caloriesTarget سعر"
                            } else {
                                "$caloriesCurrent / $caloriesTarget kcal"
                            },
                            color = TextPrimary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 2. Macro Wheel Card: Dynamic concentric rings
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .border(1.dp, BorderColor.copy(alpha = 0.6f), RoundedCornerShape(16.dp)),
            colors = CardDefaults.cardColors(containerColor = DarkCard)
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = Translation.getString("macro_wheel_title", language),
                    color = TextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp,
                    modifier = Modifier.align(Alignment.Start)
                )
                Text(
                    text = Translation.getString("macro_wheel_subtitle", language),
                    color = TextSecondary,
                    fontSize = 11.sp,
                    modifier = Modifier.align(Alignment.Start)
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Interactive concentric ring canvas
                Box(
                    modifier = Modifier.size(170.dp),
                    contentAlignment = Alignment.Center
                ) {
                    val pProgress by animateFloatAsState(targetValue = proteinCurrent / proteinTarget, animationSpec = tween(1000), label = "p")
                    val cProgress by animateFloatAsState(targetValue = carbsCurrent / carbsTarget, animationSpec = tween(1000), label = "c")
                    val fProgress by animateFloatAsState(targetValue = fatsCurrent / fatsTarget, animationSpec = tween(1000), label = "f")

                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 12.dp.toPx()
                        val size = size

                        // Outer: Protein (Emerald Green)
                        drawArc(
                            color = Color.Black.copy(alpha = 0.3f),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f),
                            size = Size(size.width - strokeWidth, size.height - strokeWidth),
                            style = Stroke(width = strokeWidth)
                        )
                        drawArc(
                            color = EmeraldGreen,
                            startAngle = -90f,
                            sweepAngle = (pProgress * 360f).coerceIn(0f, 360f),
                            useCenter = false,
                            topLeft = Offset(strokeWidth / 2f, strokeWidth / 2f),
                            size = Size(size.width - strokeWidth, size.height - strokeWidth),
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )

                        // Middle: Carbs (Electric Blue)
                        val offset2 = strokeWidth * 1.5f
                        drawArc(
                            color = Color.Black.copy(alpha = 0.3f),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = Offset(offset2 + strokeWidth / 2f, offset2 + strokeWidth / 2f),
                            size = Size(size.width - offset2 * 2 - strokeWidth, size.height - offset2 * 2 - strokeWidth),
                            style = Stroke(width = strokeWidth)
                        )
                        drawArc(
                            color = ElectricBlue,
                            startAngle = -90f,
                            sweepAngle = (cProgress * 360f).coerceIn(0f, 360f),
                            useCenter = false,
                            topLeft = Offset(offset2 + strokeWidth / 2f, offset2 + strokeWidth / 2f),
                            size = Size(size.width - offset2 * 2 - strokeWidth, size.height - offset2 * 2 - strokeWidth),
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )

                        // Inner: Fats (Cyber Orange)
                        val offset3 = strokeWidth * 3f
                        drawArc(
                            color = Color.Black.copy(alpha = 0.3f),
                            startAngle = 0f,
                            sweepAngle = 360f,
                            useCenter = false,
                            topLeft = Offset(offset3 + strokeWidth / 2f, offset3 + strokeWidth / 2f),
                            size = Size(size.width - offset3 * 2 - strokeWidth, size.height - offset3 * 2 - strokeWidth),
                            style = Stroke(width = strokeWidth)
                        )
                        drawArc(
                            color = CyberOrange,
                            startAngle = -90f,
                            sweepAngle = (fProgress * 360f).coerceIn(0f, 360f),
                            useCenter = false,
                            topLeft = Offset(offset3 + strokeWidth / 2f, offset3 + strokeWidth / 2f),
                            size = Size(size.width - offset3 * 2 - strokeWidth, size.height - offset3 * 2 - strokeWidth),
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }

                    // Centered calorie display
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$caloriesCurrent",
                            color = TextPrimary,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            fontFamily = FontFamily.SansSerif
                        )
                        Text(
                            text = Translation.getString("kcal_logged", language).uppercase(),
                            color = TextSecondary,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Legend and progress inputs
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    MacroLegend(
                        label = Translation.getString("protein", language),
                        value = if (language == AppLanguage.AR) {
                            "${proteinCurrent.toInt()}غ / ${proteinTarget.toInt()}غ"
                        } else {
                            "${proteinCurrent.toInt()}g / ${proteinTarget.toInt()}g"
                        },
                        color = EmeraldGreen,
                        onAdd = { proteinCurrent = (proteinCurrent + 15f).coerceAtMost(proteinTarget + 50f) }
                    )
                    MacroLegend(
                        label = Translation.getString("carbs", language),
                        value = if (language == AppLanguage.AR) {
                            "${carbsCurrent.toInt()}غ / ${carbsTarget.toInt()}غ"
                        } else {
                            "${carbsCurrent.toInt()}g / ${carbsTarget.toInt()}g"
                        },
                        color = ElectricBlue,
                        onAdd = { carbsCurrent = (carbsCurrent + 25f).coerceAtMost(carbsTarget + 100f) }
                    )
                    MacroLegend(
                        label = Translation.getString("fats", language),
                        value = if (language == AppLanguage.AR) {
                            "${fatsCurrent.toInt()}غ / ${fatsTarget.toInt()}غ"
                        } else {
                            "${fatsCurrent.toInt()}g / ${fatsTarget.toInt()}g"
                        },
                        color = CyberOrange,
                        onAdd = { fatsCurrent = (fatsCurrent + 5f).coerceAtMost(fatsTarget + 30f) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // 3. Next Meal Suggestion with custom photo!
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = Translation.getString("suggested_meal", language),
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Spacer(modifier = Modifier.height(10.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(1.dp, BorderColor.copy(alpha = 0.5f), RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = DarkSurface),
                shape = RoundedCornerShape(12.dp)
            ) {
                Column {
                    // Photo Banner
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_chicken_quinoa),
                            contentDescription = "Post-workout meal suggestion",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )

                        // Overlay category pill
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopStart)
                                .padding(12.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(Color.Black.copy(alpha = 0.7f))
                                .padding(horizontal = 8.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = Translation.getString("post_workout", language),
                                color = EmeraldGreen,
                                fontSize = 9.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }

                    // Meal details
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = Translation.getString("chicken_quinoa_title", language),
                                color = TextPrimary,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = if (language == AppLanguage.AR) "٥٤٠ سعر" else "540 kcal",
                                color = ElectricBlue,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold,
                                fontFamily = FontFamily.Monospace
                            )
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = Translation.getString("chicken_quinoa_desc", language),
                            color = TextSecondary,
                            fontSize = 11.sp,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Macros breakdowns
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            MealMacroTag(label = Translation.getString("protein", language), value = if (language == AppLanguage.AR) "٤٨غ" else "48g", color = EmeraldGreen, modifier = Modifier.weight(1f))
                            MealMacroTag(label = Translation.getString("carbs", language), value = if (language == AppLanguage.AR) "٦٢غ" else "62g", color = ElectricBlue, modifier = Modifier.weight(1f))
                            MealMacroTag(label = Translation.getString("fats", language), value = if (language == AppLanguage.AR) "١٢غ" else "12g", color = CyberOrange, modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun MacroLegend(
    label: String,
    value: String,
    color: Color,
    onAdd: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .background(color, RoundedCornerShape(50))
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = label,
                color = TextSecondary,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Text(
            text = value,
            color = TextPrimary,
            fontSize = 11.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily.Monospace
        )

        // Log button
        IconButton(
            onClick = onAdd,
            modifier = Modifier
                .size(24.dp)
                .background(color.copy(alpha = 0.15f), RoundedCornerShape(50))
                .border(1.dp, color.copy(alpha = 0.5f), RoundedCornerShape(50))
                .testTag("log_${label.lowercase()}")
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Log $label",
                tint = color,
                modifier = Modifier.size(14.dp)
            )
        }
    }
}

@Composable
fun MealMacroTag(
    label: String,
    value: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(Color.Black.copy(alpha = 0.2f))
            .border(1.dp, BorderColor.copy(alpha = 0.5f), RoundedCornerShape(6.dp))
            .padding(vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = label.uppercase(),
                color = TextSecondary,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = value,
                color = color,
                fontSize = 13.sp,
                fontWeight = FontWeight.ExtraBold,
                fontFamily = FontFamily.Monospace
            )
        }
    }
}
