package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.camera.view.PreviewView
import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Camera
import androidx.compose.material.icons.filled.FlashOn
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.content.ContextCompat
import com.example.ui.theme.*
import com.example.ui.translation.AppLanguage
import com.example.ui.translation.Translation
import kotlinx.coroutines.delay

@Composable
fun ScanScreen(
    isScanning: Boolean,
    progress: Float,
    statusMessage: String,
    language: AppLanguage,
    onStartScan: () -> Unit
) {
    val context = LocalContext.current
    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(context, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED
        )
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        hasCameraPermission = isGranted
    }

    // Trigger permission request on start if not granted
    LaunchedEffect(Unit) {
        if (!hasCameraPermission) {
            permissionLauncher.launch(Manifest.permission.CAMERA)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBg)
    ) {
        if (hasCameraPermission) {
            // Camera viewport
            CameraViewport(modifier = Modifier.fillMaxSize())
        } else {
            // Elegant permission prompt fallback
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(24.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Camera,
                        contentDescription = "Camera permission icon",
                        tint = ElectricBlue,
                        modifier = Modifier.size(64.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = Translation.getString("camera_access_required", language).uppercase(),
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = Translation.getString("scan_desc", language),
                        color = TextSecondary,
                        fontSize = 13.sp,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { permissionLauncher.launch(Manifest.permission.CAMERA) },
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = Translation.getString("grant_permission", language).uppercase(),
                            color = Color.Black,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        // Futuristic Holographic Scan Overlay lines and boxes
        HolographicOverlay(
            modifier = Modifier.fillMaxSize(),
            isScanning = isScanning,
            progress = progress
        )

        // Floating HUD interface panels
        if (!isScanning) {
            // Instructions Panel
            Card(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 40.dp)
                    .padding(horizontal = 20.dp)
                    .border(1.dp, BorderColor, RoundedCornerShape(12.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.75f))
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Scan info",
                        tint = ElectricBlue,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = Translation.getString("hud_instruction", language).uppercase(),
                        color = TextPrimary,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp
                    )
                }
            }

            // Bottom CTA Scan Button
            Button(
                onClick = onStartScan,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 50.dp)
                    .fillMaxWidth(0.8f)
                    .height(56.dp)
                    .testTag("execute_scan_trigger"),
                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                shape = RoundedCornerShape(28.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Trigger scan",
                        tint = Color.Black
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = Translation.getString("start_physique_scan", language).uppercase(),
                        color = Color.Black,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                }
            }
        } else {
            // Active Scanning Progress Status Modal Panel
            Card(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(24.dp)
                    .border(1.dp, EmeraldGreen, RoundedCornerShape(16.dp)),
                colors = CardDefaults.cardColors(containerColor = Color.Black.copy(alpha = 0.85f))
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.size(72.dp),
                        color = EmeraldGreen,
                        trackColor = Color.White.copy(alpha = 0.1f)
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Text(
                        text = Translation.getString("scanning_in_progress", language).uppercase(),
                        color = EmeraldGreen,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = Translation.getStatusMessage(statusMessage, language).uppercase(),
                        color = TextPrimary,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.Monospace,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    // Progress percent
                    Text(
                        text = if (language == AppLanguage.AR) {
                            "${(progress * 100).toInt()}٪ اكتمل"
                        } else {
                            "${(progress * 100).toInt()}% COMPLETE"
                        },
                        color = ElectricBlue,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = FontFamily.Monospace
                    )
                }
            }
        }
    }
}

@Composable
fun CameraViewport(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current

    val cameraProviderFuture = remember { ProcessCameraProvider.getInstance(context) }

    AndroidView(
        factory = { ctx ->
            val previewView = PreviewView(ctx)
            cameraProviderFuture.addListener({
                val cameraProvider = cameraProviderFuture.get()
                val preview = Preview.Builder().build().apply {
                    setSurfaceProvider(previewView.surfaceProvider)
                }
                val cameraSelector = CameraSelector.DEFAULT_BACK_CAMERA
                try {
                    cameraProvider.unbindAll()
                    cameraProvider.bindToLifecycle(
                        lifecycleOwner,
                        cameraSelector,
                        preview
                    )
                } catch (exc: Exception) {
                    exc.printStackTrace()
                }
            }, ContextCompat.getMainExecutor(ctx))
            previewView
        },
        modifier = modifier
    )
}

@Composable
fun HolographicOverlay(
    modifier: Modifier = Modifier,
    isScanning: Boolean,
    progress: Float
) {
    val infiniteTransition = rememberInfiniteTransition(label = "hud")
    val pulseAlpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(
            animation = tween(1200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "pulse"
    )

    // Animated scanning line swipe
    val scanLineY by infiniteTransition.animateFloat(
        initialValue = 0.15f,
        targetValue = 0.85f,
        animationSpec = infiniteRepeatable(
            animation = tween(2000, easing = LinearOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scanline"
    )

    Canvas(modifier = modifier) {
        val width = size.width
        val height = size.height

        // Draw HUD targeting frame corners (Green outline box for body)
        val frameLeft = width * 0.15f
        val frameRight = width * 0.85f
        val frameTop = height * 0.2f
        val frameBottom = height * 0.75f
        val frameWidth = frameRight - frameLeft
        val frameHeight = frameBottom - frameTop

        val hudColor = if (isScanning) EmeraldGreen else ElectricBlue
        val stroke = Stroke(width = 2.dp.toPx())

        // Draw main targeting frame
        drawRect(
            color = hudColor.copy(alpha = 0.15f),
            topLeft = Offset(frameLeft, frameTop),
            size = Size(frameWidth, frameHeight)
        )
        drawRect(
            color = hudColor.copy(alpha = pulseAlpha),
            topLeft = Offset(frameLeft, frameTop),
            size = Size(frameWidth, frameHeight),
            style = stroke
        )

        // Draw crosshairs
        val chLen = 20.dp.toPx()
        // Top-Left
        drawLine(hudColor, Offset(frameLeft, frameTop), Offset(frameLeft + chLen, frameTop), strokeWidth = 4.dp.toPx())
        drawLine(hudColor, Offset(frameLeft, frameTop), Offset(frameLeft, frameTop + chLen), strokeWidth = 4.dp.toPx())
        // Top-Right
        drawLine(hudColor, Offset(frameRight, frameTop), Offset(frameRight - chLen, frameTop), strokeWidth = 4.dp.toPx())
        drawLine(hudColor, Offset(frameRight, frameTop), Offset(frameRight, frameTop + chLen), strokeWidth = 4.dp.toPx())
        // Bottom-Left
        drawLine(hudColor, Offset(frameLeft, frameBottom), Offset(frameLeft + chLen, frameBottom), strokeWidth = 4.dp.toPx())
        drawLine(hudColor, Offset(frameLeft, frameBottom), Offset(frameLeft, frameBottom - chLen), strokeWidth = 4.dp.toPx())
        // Bottom-Right
        drawLine(hudColor, Offset(frameRight, frameBottom), Offset(frameRight - chLen, frameBottom), strokeWidth = 4.dp.toPx())
        drawLine(hudColor, Offset(frameRight, frameBottom), Offset(frameRight, frameBottom - chLen), strokeWidth = 4.dp.toPx())

        // Draw live scanning sweep bar
        if (isScanning) {
            val sweepY = frameTop + (frameHeight * scanLineY)
            drawLine(
                color = EmeraldGreen,
                start = Offset(frameLeft, sweepY),
                end = Offset(frameRight, sweepY),
                strokeWidth = 3.dp.toPx()
            )
            // Draw gradient shadow of sweep bar
            drawRect(
                brush = Brush.verticalGradient(
                    colors = listOf(EmeraldGreen.copy(alpha = 0.3f), Color.Transparent),
                    startY = sweepY - 30.dp.toPx(),
                    endY = sweepY
                ),
                topLeft = Offset(frameLeft, sweepY - 30.dp.toPx()),
                size = Size(frameWidth, 30.dp.toPx())
            )
        }
    }
}
