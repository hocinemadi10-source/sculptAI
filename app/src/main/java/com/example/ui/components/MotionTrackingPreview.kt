package com.example.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.DarkCard
import com.example.ui.theme.ElectricBlue
import kotlin.math.cos
import kotlin.math.sin
import com.example.ui.theme.EmeraldGreen
import kotlin.math.PI
import kotlin.math.atan2
import com.example.ui.translation.AppLanguage
import com.example.ui.translation.Translation

@Composable
fun MotionTrackingPreview(
    modifier: Modifier = Modifier,
    trackingPath: String = "press",
    language: AppLanguage = AppLanguage.EN
) {
    // Infinite transition for fluid motion loop
    val transition = rememberInfiniteTransition(label = "form_loop")
    val progress by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2500, easing = SineTriangleEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "motion_progress"
    )

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(DarkCard)
            .padding(12.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            val center = Offset(width / 2f, height / 2f)

            // Draw a subtle coordinate grid inside the preview
            val spacing = 20.dp.toPx()
            for (x in 0..(width / spacing).toInt()) {
                val lineX = x * spacing
                drawLine(
                    color = ElectricBlue.copy(alpha = 0.05f),
                    start = Offset(lineX, 0f),
                    end = Offset(lineX, height),
                    strokeWidth = 1f
                )
            }
            for (y in 0..(height / spacing).toInt()) {
                val lineY = y * spacing
                drawLine(
                    color = ElectricBlue.copy(alpha = 0.05f),
                    start = Offset(0f, lineY),
                    end = Offset(width, lineY),
                    strokeWidth = 1f
                )
            }

            when (trackingPath) {
                "press" -> {
                    // Bench Press or Shoulder Press motion
                    // Anchor shoulder, elbow moves, barbell moves vertically
                    val shoulderL = Offset(center.x - 50.dp.toPx(), center.y + 20.dp.toPx())
                    val shoulderR = Offset(center.x + 50.dp.toPx(), center.y + 20.dp.toPx())

                    // Barbell height shifts up and down with progress
                    val barY = center.y - 40.dp.toPx() - progress * 80.dp.toPx()
                    val barL = Offset(center.x - 110.dp.toPx(), barY)
                    val barR = Offset(center.x + 110.dp.toPx(), barY)

                    // Elaborate mechanical joint positioning
                    val elbowY = center.y + 40.dp.toPx() - progress * 20.dp.toPx()
                    val elbowL = Offset(center.x - 75.dp.toPx(), elbowY)
                    val elbowR = Offset(center.x + 75.dp.toPx(), elbowY)

                    val handL = Offset(center.x - 65.dp.toPx(), barY)
                    val handR = Offset(center.x + 65.dp.toPx(), barY)

                    // Draw motion vectors (Dashed guides)
                    drawLine(
                        color = ElectricBlue.copy(alpha = 0.2f),
                        start = Offset(center.x - 65.dp.toPx(), center.y + 40.dp.toPx()),
                        end = Offset(center.x - 65.dp.toPx(), center.y - 120.dp.toPx()),
                        strokeWidth = 2f,
                        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f))
                    )

                    // Draw muscles load glowing lines (Upper Chest load)
                    drawLine(
                        color = EmeraldGreen.copy(alpha = progress * 0.7f),
                        start = shoulderL,
                        end = shoulderR,
                        strokeWidth = 12.dp.toPx(),
                        cap = StrokeCap.Round
                    )

                    // Draw body skeletal joints
                    // Left arm
                    drawLine(ElectricBlue, shoulderL, elbowL, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    drawLine(ElectricBlue, elbowL, handL, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    // Right arm
                    drawLine(ElectricBlue, shoulderR, elbowR, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    drawLine(ElectricBlue, elbowR, handR, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)

                    // Draw joints nodes
                    drawCircle(EmeraldGreen, 5.dp.toPx(), shoulderL)
                    drawCircle(EmeraldGreen, 5.dp.toPx(), shoulderR)
                    drawCircle(ElectricBlue, 6.dp.toPx(), elbowL)
                    drawCircle(ElectricBlue, 6.dp.toPx(), elbowR)
                    drawCircle(ElectricBlue, 5.dp.toPx(), handL)
                    drawCircle(ElectricBlue, 5.dp.toPx(), handR)

                    // Draw Barbell
                    drawLine(Color.LightGray, barL, barR, strokeWidth = 6.dp.toPx(), cap = StrokeCap.Round)
                    // Barbell plates
                    drawRect(Color.Gray, Offset(barL.x - 10.dp.toPx(), barL.y - 20.dp.toPx()), androidx.compose.ui.geometry.Size(15.dp.toPx(), 40.dp.toPx()))
                    drawRect(Color.Gray, Offset(barR.x - 5.dp.toPx(), barR.y - 20.dp.toPx()), androidx.compose.ui.geometry.Size(15.dp.toPx(), 40.dp.toPx()))
                }

                "raise" -> {
                    // Lateral Dumbbell Raise motion (arcing path)
                    val shoulder = Offset(center.x, center.y + 30.dp.toPx())
                    // Angle arcs outwards from 10 deg (relaxed) to 90 deg (full raise)
                    val angleDeg = 10f + progress * 80f
                    val angleRad = angleDeg * PI / 180f
                    val armLength = 100.dp.toPx()

                    val handR = Offset(
                        shoulder.x + (armLength * cos(angleRad)).toFloat(),
                        shoulder.y - (armLength * sin(angleRad)).toFloat()
                    )
                    val handL = Offset(
                        shoulder.x - (armLength * cos(angleRad)).toFloat(),
                        shoulder.y - (armLength * sin(angleRad)).toFloat()
                    )

                    // Draw target muscle load zone (Lateral Delts)
                    drawCircle(
                        color = EmeraldGreen.copy(alpha = progress * 0.7f),
                        radius = 18.dp.toPx(),
                        center = shoulder
                    )

                    // Draw motion arc trail
                    val arcPath = androidx.compose.ui.graphics.Path().apply {
                        val numSteps = 20
                        moveTo(shoulder.x, shoulder.y)
                        for (i in 0..numSteps) {
                            val p = i / numSteps.toFloat()
                            val a = (10f + p * 80f) * PI / 180f
                            val x = shoulder.x + (armLength * cos(a)).toFloat()
                            val y = shoulder.y - (armLength * sin(a)).toFloat()
                            if (i == 0) moveTo(x, y) else lineTo(x, y)
                        }
                    }
                    drawPath(
                        path = arcPath,
                        color = ElectricBlue.copy(alpha = 0.3f),
                        style = Stroke(width = 2.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f)))
                    )

                    // Draw arms
                    drawLine(ElectricBlue, shoulder, handL, strokeWidth = 5.dp.toPx(), cap = StrokeCap.Round)
                    drawLine(ElectricBlue, shoulder, handR, strokeWidth = 5.dp.toPx(), cap = StrokeCap.Round)

                    // Joint dots
                    drawCircle(ElectricBlue, 6.dp.toPx(), shoulder)
                    drawCircle(EmeraldGreen, 5.dp.toPx(), handL)
                    drawCircle(EmeraldGreen, 5.dp.toPx(), handR)

                    // Weights
                    drawCircle(Color.Gray, 12.dp.toPx(), handL)
                    drawCircle(Color.Gray, 12.dp.toPx(), handR)
                }

                "squat" -> {
                    // Squatting skeleton
                    val footL = Offset(center.x - 45.dp.toPx(), center.y + 80.dp.toPx())
                    val footR = Offset(center.x + 45.dp.toPx(), center.y + 80.dp.toPx())

                    // Hip and knee positions change according to progress
                    val squatDepth = progress * 50.dp.toPx()
                    val hipY = center.y + 10.dp.toPx() + squatDepth
                    val hipL = Offset(center.x - 20.dp.toPx(), hipY)
                    val hipR = Offset(center.x + 20.dp.toPx(), hipY)

                    // Knees flare outwards slightly when squatting deep
                    val kneeXOffset = 45.dp.toPx() + (progress * 15.dp.toPx())
                    val kneeY = center.y + 45.dp.toPx() + (squatDepth * 0.5f)
                    val kneeL = Offset(center.x - kneeXOffset, kneeY)
                    val kneeR = Offset(center.x + kneeXOffset, kneeY)

                    val torsoTop = Offset(center.x, hipY - 60.dp.toPx())

                    // Draw quadriceps load glow
                    drawLine(
                        color = EmeraldGreen.copy(alpha = progress * 0.8f),
                        start = hipL,
                        end = kneeL,
                        strokeWidth = 14.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = EmeraldGreen.copy(alpha = progress * 0.8f),
                        start = hipR,
                        end = kneeR,
                        strokeWidth = 14.dp.toPx(),
                        cap = StrokeCap.Round
                    )

                    // Skeletal bones
                    // Spine
                    drawLine(ElectricBlue, hipL, hipR, strokeWidth = 4.dp.toPx())
                    drawLine(ElectricBlue, Offset(center.x, hipY), torsoTop, strokeWidth = 5.dp.toPx(), cap = StrokeCap.Round)
                    // Legs Left
                    drawLine(ElectricBlue, hipL, kneeL, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    drawLine(ElectricBlue, kneeL, footL, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    // Legs Right
                    drawLine(ElectricBlue, hipR, kneeR, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    drawLine(ElectricBlue, kneeR, footR, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)

                    // Joint nodes
                    drawCircle(ElectricBlue, 6.dp.toPx(), hipL)
                    drawCircle(ElectricBlue, 6.dp.toPx(), hipR)
                    drawCircle(EmeraldGreen, 6.dp.toPx(), kneeL)
                    drawCircle(EmeraldGreen, 6.dp.toPx(), kneeR)
                    drawCircle(Color.DarkGray, 6.dp.toPx(), footL)
                    drawCircle(Color.DarkGray, 6.dp.toPx(), footR)
                }

                else -> {
                    // "pulldown"
                    // Pulldown bar moving down. Anchor seat, arm pulldowns lats wing.
                    val barY = center.y - 70.dp.toPx() + progress * 75.dp.toPx()
                    val barL = Offset(center.x - 100.dp.toPx(), barY)
                    val barR = Offset(center.x + 100.dp.toPx(), barY)

                    val shoulderL = Offset(center.x - 35.dp.toPx(), center.y + 20.dp.toPx())
                    val shoulderR = Offset(center.x + 35.dp.toPx(), center.y + 20.dp.toPx())

                    // Elbows draw down and in
                    val elbowXOffset = 60.dp.toPx() - progress * 25.dp.toPx()
                    val elbowY = center.y + 40.dp.toPx() + progress * 20.dp.toPx()
                    val elbowL = Offset(center.x - elbowXOffset, elbowY)
                    val elbowR = Offset(center.x + elbowXOffset, elbowY)

                    val handL = Offset(center.x - 55.dp.toPx(), barY)
                    val handR = Offset(center.x + 55.dp.toPx(), barY)

                    // Lat wings load glowing zone
                    drawLine(
                        color = EmeraldGreen.copy(alpha = progress * 0.7f),
                        start = shoulderL,
                        end = Offset(center.x - 20.dp.toPx(), center.y + 70.dp.toPx()),
                        strokeWidth = 10.dp.toPx(),
                        cap = StrokeCap.Round
                    )
                    drawLine(
                        color = EmeraldGreen.copy(alpha = progress * 0.7f),
                        start = shoulderR,
                        end = Offset(center.x + 20.dp.toPx(), center.y + 70.dp.toPx()),
                        strokeWidth = 10.dp.toPx(),
                        cap = StrokeCap.Round
                    )

                    // Draw skeletal lines
                    drawLine(ElectricBlue, shoulderL, elbowL, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    drawLine(ElectricBlue, elbowL, handL, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    drawLine(ElectricBlue, shoulderR, elbowR, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)
                    drawLine(ElectricBlue, elbowR, handR, strokeWidth = 4.dp.toPx(), cap = StrokeCap.Round)

                    // Cable lines
                    drawLine(Color.Gray, Offset(center.x, center.y - 90.dp.toPx()), Offset(center.x, barY), strokeWidth = 2.dp.toPx())

                    // Draw bar
                    drawLine(Color.LightGray, barL, barR, strokeWidth = 5.dp.toPx(), cap = StrokeCap.Round)

                    drawCircle(ElectricBlue, 6.dp.toPx(), shoulderL)
                    drawCircle(ElectricBlue, 6.dp.toPx(), shoulderR)
                    drawCircle(EmeraldGreen, 5.dp.toPx(), elbowL)
                    drawCircle(EmeraldGreen, 5.dp.toPx(), elbowR)
                }
            }
        }

        // Animated Vector Data Overlays (Live metrics changing in corner!)
        val labelPrefix = when (trackingPath) {
            "press" -> Translation.getString("elbow_angle", language)
            "raise" -> Translation.getString("shoulder_range", language)
            "squat" -> Translation.getString("knee_depth", language)
            else -> Translation.getString("lat_contraction", language)
        }
        
        val angleText = when (trackingPath) {
            "press" -> "${(90 + progress * 85).toInt()}°"
            "raise" -> "${(10 + progress * 80).toInt()}°"
            "squat" -> "${(170 - progress * 85).toInt()}°"
            else -> "${(progress * 100).toInt()}%"
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .background(Color.Black.copy(alpha = 0.75f), RoundedCornerShape(4.dp))
                .padding(horizontal = 6.dp, vertical = 2.dp)
        ) {
            Text(
                text = "📊 $labelPrefix$angleText",
                color = ElectricBlue,
                fontSize = 10.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
        }

        Box(
            modifier = Modifier
                .align(Alignment.TopStart)
                .background(EmeraldGreen.copy(alpha = 0.2f), RoundedCornerShape(4.dp))
                .padding(horizontal = 6.dp, vertical = 2.dp)
        ) {
            Text(
                text = Translation.getString("live_motion", language).uppercase(),
                color = EmeraldGreen,
                fontSize = 9.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
        }
    }
}

// Custom Easing that simulates weightlifting velocity (explosive up, slow down)
private val SineTriangleEasing = Easing { fraction ->
    if (fraction < 0.3f) {
        // Explosive lift phase
        val t = fraction / 0.3f
        t * t
    } else {
        // Slow eccentric phase
        val t = (fraction - 0.3f) / 0.7f
        1f - t
    }
}
