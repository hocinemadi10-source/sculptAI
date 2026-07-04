package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.MotionTrackingPreview
import com.example.ui.theme.*
import com.example.ui.translation.AppLanguage
import com.example.ui.translation.Translation
import com.example.ui.viewmodel.SculptViewModel
import com.example.ui.viewmodel.WorkoutExercise
import kotlinx.coroutines.flow.firstOrNull

@Composable
fun TrainingScreen(
    viewModel: SculptViewModel,
    userGoal: String,
    language: AppLanguage
) {
    val selectedDayIndex by viewModel.currentDayIndex.collectAsState()
    val workout = remember(selectedDayIndex, userGoal) {
        viewModel.getWorkoutForDay(selectedDayIndex, userGoal)
    }

    val daysOfWeek = remember(language) {
        Translation.getDaysList(language)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Screen Header
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            Text(
                text = Translation.getString("training_header", language),
                color = TextPrimary,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.sp
            )
            Text(
                text = Translation.getString("training_subtitle", language),
                color = TextSecondary,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 1. Calendar Integration: Weekly calendar across the top
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            daysOfWeek.forEachIndexed { index, day ->
                val isSelected = index == selectedDayIndex
                val isRestDay = index == 3 // Thursday is rest day for both bulking & cutting in our preset data

                Box(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (isSelected) {
                                if (userGoal == "BULKING") EmeraldGreen else ElectricBlue
                            } else DarkSurface
                        )
                        .border(
                            width = 1.dp,
                            color = if (isSelected) Color.Transparent else BorderColor,
                            shape = RoundedCornerShape(10.dp)
                        )
                        .clickable { viewModel.selectDay(index) }
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = day,
                            color = if (isSelected) Color.Black else TextSecondary,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        // Visual dot representing active vs rest
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .background(
                                    if (isSelected) {
                                        Color.Black
                                    } else if (isRestDay) {
                                        CyberOrange
                                    } else {
                                        ElectricBlue.copy(alpha = 0.5f)
                                    },
                                    RoundedCornerShape(50)
                                )
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // 2. Specific Deficit Workouts details header
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .border(1.dp, BorderColor, RoundedCornerShape(12.dp)),
            colors = CardDefaults.cardColors(containerColor = DarkSurface)
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(
                    text = Translation.getWorkoutTitle(workout.title, language).uppercase(),
                    color = if (userGoal == "BULKING") EmeraldGreen else ElectricBlue,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = FontFamily.Monospace
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(6.dp)
                            .background(CyberOrange, RoundedCornerShape(50))
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = Translation.getString("workout_focus", language) + Translation.getWorkoutFocusGeneral(workout.focus, language),
                        color = TextPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // 3. Exercise list with Expandable Form Previews & Complete Checkboxes
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            items(workout.exercises) { exercise ->
                ExerciseCard(
                    exercise = exercise,
                    dayIndex = selectedDayIndex,
                    viewModel = viewModel,
                    language = language
                )
            }
        }
    }
}

@Composable
fun ExerciseCard(
    exercise: WorkoutExercise,
    dayIndex: Int,
    viewModel: SculptViewModel,
    language: AppLanguage
) {
    var isCompleted by remember { mutableStateOf(false) }

    // Reactively collect completion status from Database
    LaunchedEffect(dayIndex, exercise.name) {
        viewModel.isExerciseCompleted(dayIndex, exercise.name).collect { completed ->
            isCompleted = completed
        }
    }

    var showFormPreview by remember { mutableStateOf(true) } // Default visible for instructional clarity

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = if (isCompleted) EmeraldGreen.copy(alpha = 0.5f) else BorderColor.copy(alpha = 0.6f),
                shape = RoundedCornerShape(12.dp)
            ),
        colors = CardDefaults.cardColors(containerColor = DarkCard)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            // Exercise Title and Checkbox Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = Translation.getExerciseName(exercise.name, language),
                        color = TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = Translation.getExerciseFocus(exercise.focus, language),
                        color = if (exercise.focus.contains("Deficit")) CyberOrange else EmeraldGreen,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.SansSerif
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = if (language == AppLanguage.AR) {
                            // Convert English reps syntax "4 Sets x 10, 8, 8, 6 Reps" to clean Arabic equivalents if desired,
                            // or keep as-is with Arabic numbers or just translate general labels.
                            exercise.sets
                                .replace("Sets", "جولات")
                                .replace("Reps", "تكرارات")
                                .replace("Session", "جلسة")
                                .replace("Mins", "دقائق")
                                .replace("Passes", "مرات")
                                .replace("Rounds", "جولات")
                        } else {
                            exercise.sets
                        },
                        color = TextSecondary,
                        fontSize = 11.sp,
                        fontFamily = FontFamily.Monospace
                    )
                }

                // Completion Checkbox (M3 Switch or Custom Checkbox Box)
                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .background(if (isCompleted) EmeraldGreen else Color.Black.copy(alpha = 0.4f))
                        .border(
                            width = 1.dp,
                            color = if (isCompleted) Color.Transparent else BorderColor,
                            shape = RoundedCornerShape(6.dp)
                        )
                        .clickable {
                            viewModel.toggleExerciseCompleted(dayIndex, exercise.name, !isCompleted)
                        }
                        .testTag("exercise_checkbox_${exercise.name.replace(" ", "_")}"),
                    contentAlignment = Alignment.Center
                ) {
                    if (isCompleted) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Completed mark",
                            tint = Color.Black,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Expandable form tutorial controller
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { showFormPreview = !showFormPreview }
                    .background(Color.Black.copy(alpha = 0.2f), RoundedCornerShape(6.dp))
                    .padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Play preview",
                    tint = ElectricBlue,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (showFormPreview) {
                        Translation.getString("hide_form", language)
                    } else {
                        Translation.getString("show_form", language)
                    },
                    color = ElectricBlue,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }

            // 4. Motion-tracking visual preview & text instructions
            if (showFormPreview) {
                Spacer(modifier = Modifier.height(10.dp))
                MotionTrackingPreview(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(130.dp),
                    trackingPath = exercise.trackingPath,
                    language = language
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = Translation.getExerciseInstructions(exercise.instructions, language),
                    color = TextSecondary,
                    fontSize = 11.sp,
                    lineHeight = 16.sp
                )
            }
        }
    }
}
