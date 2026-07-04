package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.screens.*
import com.example.ui.theme.DarkBg
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldGreen
import com.example.ui.translation.AppLanguage
import com.example.ui.translation.Translation
import com.example.ui.viewmodel.SculptViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: SculptViewModel = viewModel()
            val language by viewModel.language.collectAsState()
            
            // Set dynamic Layout Direction based on language (AR -> Right-to-Left, EN -> Left-to-Right)
            val layoutDirection = if (language == AppLanguage.AR) LayoutDirection.Rtl else LayoutDirection.Ltr
            
            CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
                MyApplicationTheme {
                    MainContent(viewModel = viewModel, language = language)
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainContent(
    viewModel: SculptViewModel,
    language: AppLanguage
) {
    val latestScan by viewModel.latestScan.collectAsState()
    val userGoal by viewModel.userGoal.collectAsState()

    val isScanning by viewModel.isScanning.collectAsState()
    val scanProgress by viewModel.scanProgress.collectAsState()
    val scanStatusMessage by viewModel.scanStatusMessage.collectAsState()

    // Screen State Tracker
    // 0 = Dashboard, 1 = Analysis, 2 = Training, 3 = Nutrition, 4 = Camera Scanning Screen
    var currentTab by remember { mutableStateOf(0) }

    Scaffold(
        modifier = Modifier.fillMaxSize().background(DarkBg),
        bottomBar = {
            // Hide bottom bar completely in camera scan mode to give a full-bleed cinematic camera HUD
            if (currentTab != 4) {
                NavigationBar(
                    containerColor = Color(0xFF0F172A),
                    tonalElevation = 8.dp,
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .testTag("app_navigation_bar")
                ) {
                    NavigationBarItem(
                        selected = currentTab == 0,
                        onClick = { currentTab = 0 },
                        icon = { Icon(imageVector = Icons.Default.Dashboard, contentDescription = "Dashboard") },
                        label = { Text(Translation.getString("dashboard", language), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Black,
                            selectedTextColor = EmeraldGreen,
                            indicatorColor = EmeraldGreen,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray
                        ),
                        modifier = Modifier.testTag("nav_tab_dashboard")
                    )

                    NavigationBarItem(
                        selected = currentTab == 1,
                        onClick = { currentTab = 1 },
                        icon = { Icon(imageVector = Icons.Default.Accessibility, contentDescription = "3D Analysis") },
                        label = { Text(Translation.getString("analysis", language), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Black,
                            selectedTextColor = ElectricBlue,
                            indicatorColor = ElectricBlue,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray
                        ),
                        modifier = Modifier.testTag("nav_tab_analysis")
                    )

                    NavigationBarItem(
                        selected = currentTab == 2,
                        onClick = { currentTab = 2 },
                        icon = { Icon(imageVector = Icons.Default.FitnessCenter, contentDescription = "Workouts") },
                        label = { Text(Translation.getString("workouts", language), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Black,
                            selectedTextColor = EmeraldGreen,
                            indicatorColor = EmeraldGreen,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray
                        ),
                        modifier = Modifier.testTag("nav_tab_workouts")
                    )

                    NavigationBarItem(
                        selected = currentTab == 3,
                        onClick = { currentTab = 3 },
                        icon = { Icon(imageVector = Icons.Default.RestaurantMenu, contentDescription = "Nutrition") },
                        label = { Text(Translation.getString("nutrition", language), fontSize = 10.sp) },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.Black,
                            selectedTextColor = ElectricBlue,
                            indicatorColor = ElectricBlue,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray
                        ),
                        modifier = Modifier.testTag("nav_tab_nutrition")
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    bottom = if (currentTab == 4) 0.dp else innerPadding.calculateBottomPadding(),
                    top = if (currentTab == 4) 0.dp else innerPadding.calculateTopPadding()
                )
        ) {
            when (currentTab) {
                0 -> DashboardScreen(
                    scan = latestScan,
                    language = language,
                    onLanguageToggle = { viewModel.setLanguage(it) },
                    onNavigateToScan = { currentTab = 4 },
                    onNavigateToAnalysis = { currentTab = 1 },
                    onNavigateToTraining = { currentTab = 2 },
                    onNavigateToNutrition = { currentTab = 3 }
                )
                1 -> AnalysisScreen(
                    scan = latestScan,
                    currentGoal = userGoal,
                    language = language,
                    onGoalChanged = { viewModel.setUserGoal(it) }
                )
                2 -> TrainingScreen(
                    viewModel = viewModel,
                    userGoal = userGoal,
                    language = language
                )
                3 -> NutritionScreen(
                    currentGoal = userGoal,
                    language = language
                )
                4 -> ScanScreen(
                    isScanning = isScanning,
                    progress = scanProgress,
                    statusMessage = scanStatusMessage,
                    language = language,
                    onStartScan = {
                        viewModel.startScan()
                    }
                )
            }
        }
    }

    // Return back from scanning state once complete
    LaunchedEffect(isScanning) {
        if (!isScanning && currentTab == 4 && scanProgress >= 1.0f) {
            currentTab = 0 // Go back to dashboard to view the fresh updated heatmap!
        }
    }
}
