package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import com.example.ui.theme.CyberOrange
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldGreen
import androidx.compose.ui.unit.dp
import kotlin.math.cos
import kotlin.math.sin

// 3D Point Representation
data class Point3D(val x: Float, val y: Float, val z: Float, val muscleName: String? = null) {
    // Project 3D point onto 2D screen with rotation
    fun project(width: Float, height: Float, yaw: Float, pitch: Float, scale: Float): Offset {
        // Rotate around Y axis (yaw)
        val cosY = cos(yaw)
        val sinY = sin(yaw)
        val x1 = x * cosY - z * sinY
        val z1 = x * sinY + z * cosY

        // Rotate around X axis (pitch)
        val cosP = cos(pitch)
        val sinP = sin(pitch)
        val y2 = y * cosP - z1 * sinP
        val z2 = y * sinP + z1 * cosP

        // Perspective projection
        val distance = 4.0f
        val perspective = distance / (distance - z2)
        val screenX = width / 2f + x1 * scale * perspective
        val screenY = height / 2f - y2 * scale * perspective // negative y is up in cartesian but down on screen
        return Offset(screenX, screenY)
    }
}

// 3D Polygon/Face
data class Face(val indices: List<Int>, val colorType: String, val label: String? = null)

@Composable
fun ThreeDHeatmap(
    modifier: Modifier = Modifier,
    lateralDeltsDeficit: Float = -15.0f,
    upperChestDeficit: Float = -10.0f,
    latsDev: Float = 5.0f,
    quadsDev: Float = 12.0f,
    tricepsDeficit: Float = -5.0f,
    isZoomed: Boolean = false
) {
    // Rotation states
    var yaw by remember { mutableStateOf(0.4f) } // starting slight rotation
    var pitch by remember { mutableStateOf(0.1f) }

    // 3D Vertices for a sculpted athletic human physique
    val vertices = remember {
        listOf(
            Point3D(0.0f, 1.4f, 0.0f, "Head"),          // 0: Head top
            Point3D(0.0f, 1.1f, 0.0f, "Neck"),          // 1: Neck
            Point3D(-0.6f, 0.9f, 0.0f, "Shoulder L"),   // 2: Shoulder L
            Point3D(0.6f, 0.9f, 0.0f, "Shoulder R"),    // 3: Shoulder R
            Point3D(-0.3f, 0.75f, 0.15f, "Upper Chest L"), // 4: Upper Chest L
            Point3D(0.3f, 0.75f, 0.15f, "Upper Chest R"),  // 5: Upper Chest R
            Point3D(-0.35f, 0.5f, 0.12f, "Abs L"),       // 6: Abs L
            Point3D(0.35f, 0.5f, 0.12f, "Abs R"),        // 7: Abs R
            Point3D(-0.7f, 0.5f, -0.1f, "Lats L"),       // 8: Lat L
            Point3D(0.7f, 0.5f, -0.1f, "Lats R"),        // 9: Lat R
            Point3D(-0.35f, 0.1f, 0.05f, "Hip L"),       // 10: Hip L
            Point3D(0.35f, 0.1f, 0.05f, "Hip R"),        // 11: Hip R
            Point3D(-0.4f, -0.6f, 0.1f, "Quad L"),       // 12: Quad L
            Point3D(0.4f, -0.6f, 0.1f, "Quad R"),        // 13: Quad R
            Point3D(-0.35f, -1.2f, 0.05f, "Calf L"),     // 14: Calf L
            Point3D(0.35f, -1.2f, 0.05f, "Calf R"),      // 15: Calf R
            Point3D(-0.8f, 0.65f, -0.15f, "Triceps L"),  // 16: Triceps L
            Point3D(0.8f, 0.65f, -0.15f, "Triceps R"),   // 17: Triceps R
            Point3D(-0.75f, 0.3f, -0.1f, "Forearm L"),   // 18: Forearm L
            Point3D(0.75f, 0.3f, -0.1f, "Forearm R"),    // 19: Forearm R
            Point3D(-0.85f, 0.85f, 0.05f, "Lateral Delt L"), // 20: Lateral Delt L
            Point3D(0.85f, 0.85f, 0.05f, "Lateral Delt R")  // 21: Lateral Delt R
        )
    }

    // Connect vertices to form polygons/faces. Color types will dictate heatmap colors
    val faces = remember {
        listOf(
            // Chest
            Face(listOf(1, 2, 4, 1), "CHEST", "Upper Chest"),
            Face(listOf(1, 3, 5, 1), "CHEST", "Upper Chest"),
            Face(listOf(4, 5, 7, 6), "ABS", "Abs Core"),

            // Lateral Delts
            Face(listOf(2, 20, 16, 2), "LATERAL_DELT", "Lateral Delts"),
            Face(listOf(3, 21, 17, 3), "LATERAL_DELT", "Lateral Delts"),

            // Triceps (Arm Back)
            Face(listOf(16, 18, 8, 16), "TRICEPS", "Triceps"),
            Face(listOf(17, 19, 9, 17), "TRICEPS", "Triceps"),

            // Lats (Back wing)
            Face(listOf(2, 8, 10, 6, 2), "LATS", "Lats"),
            Face(listOf(3, 9, 11, 7, 3), "LATS", "Lats"),

            // Abs / Waist
            Face(listOf(6, 7, 11, 10), "ABS", "Core"),

            // Quads (Thighs)
            Face(listOf(10, 12, 14, 10), "QUADS", "Quads"),
            Face(listOf(11, 13, 15, 11), "QUADS", "Quads"),

            // Head & Neck (Simple wireframe)
            Face(listOf(0, 1, 2, 0), "DEFAULT"),
            Face(listOf(0, 1, 3, 0), "DEFAULT")
        )
    }

    // Helper to get color of face based on muscle development/deficit
    fun getFaceColor(type: String): Color {
        return when (type) {
            "LATERAL_DELT" -> {
                if (lateralDeltsDeficit < 0) {
                    CyberOrange.copy(alpha = 0.55f)
                } else EmeraldGreen.copy(alpha = 0.55f)
            }
            "CHEST" -> {
                if (upperChestDeficit < 0) {
                    CyberOrange.copy(alpha = 0.50f)
                } else EmeraldGreen.copy(alpha = 0.50f)
            }
            "TRICEPS" -> {
                if (tricepsDeficit < 0) {
                    CyberOrange.copy(alpha = 0.45f)
                } else EmeraldGreen.copy(alpha = 0.45f)
            }
            "LATS" -> {
                if (latsDev < 0) {
                    CyberOrange.copy(alpha = 0.45f)
                } else EmeraldGreen.copy(alpha = 0.50f)
            }
            "QUADS" -> {
                if (quadsDev < 0) {
                    CyberOrange.copy(alpha = 0.45f)
                } else EmeraldGreen.copy(alpha = 0.50f)
            }
            "ABS" -> ElectricBlue.copy(alpha = 0.25f)
            else -> ElectricBlue.copy(alpha = 0.15f)
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .pointerInput(Unit) {
                detectDragGestures { change, dragAmount ->
                    change.consume()
                    // Drag adjusts yaw (y-rotation) and pitch (x-rotation)
                    yaw += dragAmount.x * 0.007f
                    pitch += dragAmount.y * 0.007f
                }
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val width = size.width
            val height = size.height
            // Scale dynamically based on size and zoom state
            val baseScale = size.minDimension * 0.38f
            val scale = if (isZoomed) baseScale * 1.35f else baseScale

            // Draw grid backdrop
            val gridSize = 40.dp.toPx()
            val gridColor = ElectricBlue.copy(alpha = 0.06f)
            for (x in 0..(width / gridSize).toInt()) {
                val startX = x * gridSize
                drawLine(gridColor, Offset(startX, 0f), Offset(startX, height), strokeWidth = 1f)
            }
            for (y in 0..(height / gridSize).toInt()) {
                val startY = y * gridSize
                drawLine(gridColor, Offset(0f, startY), Offset(width, startY), strokeWidth = 1f)
            }

            // Project all vertices first
            val projectedPoints = vertices.map { pt ->
                pt.project(width, height, yaw, pitch, scale)
            }

            // Render all polygons (Faces)
            // Sort faces by average depth so we draw back faces first (simple Painters Algorithm)
            val sortedFaces = faces.map { face ->
                val rotatedZ = face.indices.map { index ->
                    val pt = vertices[index]
                    val x1 = pt.x * sin(yaw) + pt.z * cos(yaw)
                    val y2 = pt.y * sin(pitch) + x1 * cos(pitch)
                    y2
                }.average()
                face to rotatedZ
            }.sortedBy { it.second }.map { it.first }

            // Draw polygons
            sortedFaces.forEach { face ->
                val path = Path().apply {
                    if (face.indices.isNotEmpty()) {
                        val firstPt = projectedPoints[face.indices[0]]
                        moveTo(firstPt.x, firstPt.y)
                        for (i in 1 until face.indices.size) {
                            val pt = projectedPoints[face.indices[i]]
                            lineTo(pt.x, pt.y)
                        }
                        close()
                    }
                }

                // Draw solid glowing fills
                drawPath(
                    path = path,
                    color = getFaceColor(face.colorType)
                )

                // Draw wireframe overlay lines
                val outlineColor = when (face.colorType) {
                    "LATERAL_DELT" -> if (lateralDeltsDeficit < 0) CyberOrange else EmeraldGreen
                    "CHEST" -> if (upperChestDeficit < 0) CyberOrange else EmeraldGreen
                    "TRICEPS" -> if (tricepsDeficit < 0) CyberOrange else EmeraldGreen
                    "LATS" -> EmeraldGreen
                    "QUADS" -> EmeraldGreen
                    else -> ElectricBlue.copy(alpha = 0.5f)
                }

                drawPath(
                    path = path,
                    color = outlineColor,
                    style = Stroke(width = 3.dp.toPx())
                )
            }

            // Draw node dots
            projectedPoints.forEachIndexed { idx, offset ->
                val name = vertices[idx].muscleName
                val dotColor = when {
                    name?.contains("Delt") == true && lateralDeltsDeficit < 0 -> CyberOrange
                    name?.contains("Chest") == true && upperChestDeficit < 0 -> CyberOrange
                    name?.contains("Triceps") == true && tricepsDeficit < 0 -> CyberOrange
                    name?.contains("Lats") == true -> EmeraldGreen
                    name?.contains("Quad") == true -> EmeraldGreen
                    else -> ElectricBlue
                }

                drawCircle(
                    color = dotColor,
                    radius = 5.dp.toPx(),
                    center = offset
                )

                // Outer pulsing ring for hot spots
                if ((name?.contains("Delt") == true && lateralDeltsDeficit < 0) ||
                    (name?.contains("Chest") == true && upperChestDeficit < 0)) {
                    drawCircle(
                        color = CyberOrange.copy(alpha = 0.4f),
                        radius = 12.dp.toPx(),
                        center = offset,
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                }
            }
        }
    }
}
