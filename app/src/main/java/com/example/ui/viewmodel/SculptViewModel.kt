package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppDatabase
import com.example.data.ScanHistory
import com.example.data.SculptRepository
import com.example.data.WorkoutLog
import com.example.ui.translation.AppLanguage
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

// Workout structure
data class WorkoutExercise(
    val name: String,
    val focus: String,
    val instructions: String,
    val sets: String,
    val trackingPath: String // e.g., "press", "raise", "squat", "pulldown"
)

data class DayWorkout(
    val title: String,
    val focus: String,
    val exercises: List<WorkoutExercise>
)

class SculptViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: SculptRepository

    // Database Flows
    val latestScan: StateFlow<ScanHistory?>
    val allScans: StateFlow<List<ScanHistory>>
    val allWorkoutLogs: StateFlow<List<WorkoutLog>>

    // Language state (ARABIC is the primary and default language)
    private val _language = MutableStateFlow(AppLanguage.AR)
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    // UI States
    private val _currentDayIndex = MutableStateFlow(0) // 0 = Monday, ..., 6 = Sunday
    val currentDayIndex: StateFlow<Int> = _currentDayIndex.asStateFlow()


    private val _userGoal = MutableStateFlow("BULKING") // BULKING or CUTTING
    val userGoal: StateFlow<String> = _userGoal.asStateFlow()

    private val _isScanning = MutableStateFlow(false)
    val isScanning: StateFlow<Boolean> = _isScanning.asStateFlow()

    private val _scanProgress = MutableStateFlow(0f) // 0.0 to 1.0 during scan
    val scanProgress: StateFlow<Float> = _scanProgress.asStateFlow()

    private val _scanStatusMessage = MutableStateFlow("")
    val scanStatusMessage: StateFlow<String> = _scanStatusMessage.asStateFlow()

    init {
        val database = AppDatabase.getDatabase(application)
        repository = SculptRepository(database.scanHistoryDao(), database.workoutLogDao())

        // Collect database flows into state flows
        latestScan = repository.latestScan
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

        allScans = repository.allScans
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        allWorkoutLogs = repository.allWorkoutLogs
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

        // Seed initial data and listen to userGoal
        viewModelScope.launch {
            repository.seedInitialDataIfEmpty()
            latestScan.collect { scan ->
                if (scan != null) {
                    _userGoal.value = scan.goal
                }
            }
        }
    }

    // Workouts Mapping based on Goal
    fun getWorkoutForDay(dayIndex: Int, goal: String): DayWorkout {
        return if (goal == "BULKING") {
            getBulkingWorkout(dayIndex)
        } else {
            getCuttingWorkout(dayIndex)
        }
    }

    // Change Goal
    fun setUserGoal(goal: String) {
        _userGoal.value = goal
        viewModelScope.launch {
            val latest = latestScan.value
            if (latest != null) {
                repository.insertScan(latest.copy(id = 0, goal = goal, timestamp = System.currentTimeMillis()))
            } else {
                repository.insertScan(
                    ScanHistory(
                        lateralDelts = -15.0f,
                        upperChest = -10.0f,
                        lats = 5.0f,
                        quads = 12.0f,
                        triceps = -5.0f,
                        goal = goal
                    )
                )
            }
        }
    }

    // Set App Language
    fun setLanguage(lang: AppLanguage) {
        _language.value = lang
    }

    // Select Calendar Day
    fun selectDay(index: Int) {
        _currentDayIndex.value = index
    }

    // Toggle Exercise Completion
    fun toggleExerciseCompleted(dayIndex: Int, exerciseName: String, completed: Boolean) {
        viewModelScope.launch {
            repository.logWorkoutExercise(dayIndex, exerciseName, completed)
        }
    }

    // Check if an exercise is completed
    fun isExerciseCompleted(dayIndex: Int, exerciseName: String): Flow<Boolean> {
        return allWorkoutLogs.map { logs ->
            logs.any { it.workoutDayIndex == dayIndex && it.exerciseName == exerciseName }
        }
    }

    // Simulate 3D Scan Workflow
    fun startScan() {
        _isScanning.value = true
        _scanProgress.value = 0f
        _scanStatusMessage.value = "Initializing Camera & 3D Sensor..."

        viewModelScope.launch {
            val steps = listOf(
                "Initializing Camera & 3D Sensor..." to 0.1f,
                "Position your full body in the frame..." to 0.25f,
                "Capturing Front Pose [Keep Still]..." to 0.45f,
                "Capturing Lateral Side Angle..." to 0.65f,
                "Analyzing Volume Mesh against Normalized Model..." to 0.85f,
                "Generating 3D Heatmap Deficit Report..." to 1.0f
            )

            for (step in steps) {
                _scanStatusMessage.value = step.first
                var current = _scanProgress.value
                val target = step.second
                while (current < target) {
                    current += 0.05f
                    _scanProgress.value = current.coerceAtMost(1.0f)
                    kotlinx.coroutines.delay(120)
                }
                kotlinx.coroutines.delay(300)
            }

            // Successfully processed - insert new randomized/improved scan
            // This shows real state change where deficits get updated!
            val updatedChest = (-12f + (Math.random() * 4).toFloat()).coerceIn(-20f, 15f)
            val updatedDelts = (-14f + (Math.random() * 5).toFloat()).coerceIn(-25f, 15f)
            val updatedLats = (6f + (Math.random() * 3).toFloat()).coerceIn(-20f, 25f)
            val updatedQuads = (13f + (Math.random() * 3).toFloat()).coerceIn(-20f, 25f)
            val updatedTriceps = (-4f + (Math.random() * 3).toFloat()).coerceIn(-20f, 25f)

            repository.insertScan(
                ScanHistory(
                    lateralDelts = Math.round(updatedDelts * 10) / 10f,
                    upperChest = Math.round(updatedChest * 10) / 10f,
                    lats = Math.round(updatedLats * 10) / 10f,
                    quads = Math.round(updatedQuads * 10) / 10f,
                    triceps = Math.round(updatedTriceps * 10) / 10f,
                    goal = _userGoal.value
                )
            )

            _scanStatusMessage.value = "Scan Completed! 3D Heatmap Generated."
            kotlinx.coroutines.delay(1000)
            _isScanning.value = false
        }
    }

    private fun getBulkingWorkout(dayIndex: Int): DayWorkout {
        return when (dayIndex) {
            0 -> DayWorkout(
                title = "Monday - Push Day",
                focus = "Upper Chest & Lateral Angles",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Incline Dumbbell Press",
                        focus = "Focus: Upper Chest Deficit (-10%)",
                        instructions = "Set bench to 30-degree incline. Lower dumbbells in a controlled motion to the upper portion of your pectoral muscles, then press vertically keeping shoulders neutral.",
                        sets = "4 Sets x 10, 8, 8, 6 Reps (Progressive Overload)",
                        trackingPath = "press"
                    ),
                    WorkoutExercise(
                        name = "Lateral Dumbbell Raises",
                        focus = "Focus: Lateral Delts Deficit (-15%)",
                        instructions = "Slight torso lean forward. Raise arms in a wide outward arc, leading with elbows to target the lateral head of the shoulder. Avoid swinging.",
                        sets = "4 Sets x 15, 12, 12, 10 Reps (Drop set on last)",
                        trackingPath = "raise"
                    ),
                    WorkoutExercise(
                        name = "Overhead Cable Extensions",
                        focus = "Focus: Triceps Long-Head (-5%)",
                        instructions = "Hold rope attachment overhead. Keep elbows tucked forward, flare them slightly only at the absolute lock-out, squeezing long-head triceps.",
                        sets = "3 Sets x 12, 10, 10 Reps",
                        trackingPath = "press"
                    ),
                    WorkoutExercise(
                        name = "Machine Pec Flyes",
                        focus = "Focus: Upper Chest Contraction",
                        instructions = "Keep elbows bent in a fixed position. Sweep arms forward, concentrating the force purely on bringing the upper collarbones closer.",
                        sets = "3 Sets x 12 Reps (Slow Negative)",
                        trackingPath = "raise"
                    )
                )
            )
            1 -> DayWorkout(
                title = "Tuesday - Pull Day",
                focus = "Lat Width & Back Thickness",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Wide-Grip Lat Pulldowns",
                        focus = "Focus: Lat Volume (+5%)",
                        instructions = "Grip pulldown bar wide. Pull down leading with elbows to your upper chest, pulling shoulder blades down and back, feeling a full squeeze in lats.",
                        sets = "4 Sets x 10, 8, 8, 8 Reps",
                        trackingPath = "pulldown"
                    ),
                    WorkoutExercise(
                        name = "Incline Dumbbell Rows",
                        focus = "Focus: Upper Mid-Back",
                        instructions = "Lie face down on a 45-degree incline bench. Pull dumbbells up towards hips, squeezing shoulder blades together intensely.",
                        sets = "3 Sets x 12, 10, 10 Reps",
                        trackingPath = "press"
                    ),
                    WorkoutExercise(
                        name = "Face Pulls",
                        focus = "Focus: Rear Deltoids",
                        instructions = "Pull rope toward nose, flaring elbows outwards. Perform a 'double biceps' pose at the peak of the contraction.",
                        sets = "4 Sets x 15 Reps",
                        trackingPath = "raise"
                    )
                )
            )
            2 -> DayWorkout(
                title = "Wednesday - Leg Day",
                focus = "Quad Sweep & Deep Depth",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Barbell Back Squats",
                        focus = "Focus: Quads Volume (+12%)",
                        instructions = "Descend with hips back and down. Keep chest elevated, knees aligned with toes. Drive up through heels maintaining brace.",
                        sets = "4 Sets x 8, 6, 6, 4 Reps",
                        trackingPath = "squat"
                    ),
                    WorkoutExercise(
                        name = "Leg Extensions",
                        focus = "Focus: Quad Tear-Drop",
                        instructions = "Extend legs fully, squeezing quadriceps for 1 full second at the peak of contraction. Control the eccentric release.",
                        sets = "3 Sets x 15, 12, 12 Reps",
                        trackingPath = "press"
                    ),
                    WorkoutExercise(
                        name = "Seated Calf Raises",
                        focus = "Focus: Soleus Stretch",
                        instructions = "Lower heels down fully to feel calf muscle stretch, then press high on balls of feet. Hold extension.",
                        sets = "4 Sets x 15 Reps",
                        trackingPath = "squat"
                    )
                )
            )
            3 -> DayWorkout(
                title = "Thursday - Rest & Repair",
                focus = "Active Recovery & Mobility",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Myofascial Foam Rolling",
                        focus = "Focus: Total Body Circulation",
                        instructions = "Roll out lateral delts, quads, and upper back. Spend 90 seconds on tight spots, breathing slowly.",
                        sets = "1 Session x 15 Mins",
                        trackingPath = "raise"
                    ),
                    WorkoutExercise(
                        name = "Dynamic Chest Stretch",
                        focus = "Focus: Shoulder Mobility",
                        instructions = "Hold a resistance band, perform light overhead passes to stretch pectorals and stabilize shoulders.",
                        sets = "3 Sets x 10 Passes",
                        trackingPath = "press"
                    )
                )
            )
            4 -> DayWorkout(
                title = "Friday - Upper Focused",
                focus = "Pectoral & Deltoid Deficit Sweeps",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Incline Barbell Press",
                        focus = "Focus: Upper Chest Angle",
                        instructions = "Controlled press. Bring bar down to 2 inches below collarbone, then drive upwards dynamically.",
                        sets = "4 Sets x 8, 8, 6, 6 Reps",
                        trackingPath = "press"
                    ),
                    WorkoutExercise(
                        name = "Arnold Press",
                        focus = "Focus: Front & Lateral Delts",
                        instructions = "Start with palms facing you. Press overhead while rotating wrists so palms face forward at the top.",
                        sets = "3 Sets x 12, 10, 10 Reps",
                        trackingPath = "press"
                    ),
                    WorkoutExercise(
                        name = "Weighted Chest Dips",
                        focus = "Focus: Lower Chest & Triceps",
                        instructions = "Lean torso forward slightly. Dip down comfortably, and drive up focusing squeeze in triceps and chest.",
                        sets = "3 Sets x 10, 8, 8 Reps",
                        trackingPath = "squat"
                    )
                )
            )
            5 -> DayWorkout(
                title = "Saturday - Arms & Delts Pump",
                focus = "Maximum Density Side-Delts",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Cable Lateral Raises",
                        focus = "Focus: Continuous Tension Lateral Delts",
                        instructions = "Set cable height to bottom. Raise hand laterally, keeping constant load on side-delts. Avoid torso swaying.",
                        sets = "4 Sets x 15, 15, 12, 12 Reps",
                        trackingPath = "raise"
                    ),
                    WorkoutExercise(
                        name = "Skull Crushers",
                        focus = "Focus: Triceps Long-Head Mass",
                        instructions = "Lie on flat bench. Lower EZ bar to forehead by bending at elbows. Press back up keeping elbows stationary.",
                        sets = "3 Sets x 12, 10, 8 Reps",
                        trackingPath = "press"
                    ),
                    WorkoutExercise(
                        name = "Incline Bicep Curls",
                        focus = "Focus: Long Head Peak",
                        instructions = "Lie on incline bench, arms hanging. Curl dumbbells up without moving elbows forward.",
                        sets = "3 Sets x 12 Reps",
                        trackingPath = "raise"
                    )
                )
            )
            else -> DayWorkout(
                title = "Sunday - Cardio & Rest",
                focus = "Hypertrophic Recovery",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Low-Intensity Steady State",
                        focus = "Focus: Aerobic Base",
                        instructions = "Cardio session on treadmill at 12% incline, 3.0 mph. Keep heart rate around 130 bpm.",
                        sets = "1 Session x 35 Mins",
                        trackingPath = "squat"
                    )
                )
            )
        }
    }

    private fun getCuttingWorkout(dayIndex: Int): DayWorkout {
        return when (dayIndex) {
            0 -> DayWorkout(
                title = "Monday - High Density Push",
                focus = "Sculpting Chest & Lateral Delts",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Incline Dumbbell Press (High Reps)",
                        focus = "Focus: Deficit Core Sweep",
                        instructions = "Focused high volume. Squeeze upper chest with a 2-second isometric peak contraction at the top.",
                        sets = "4 Sets x 15, 15, 12, 12 Reps",
                        trackingPath = "press"
                    ),
                    WorkoutExercise(
                        name = "Leaning Cable Lateral Raise",
                        focus = "Focus: Side Delt Shred",
                        instructions = "Lean away from cable machine. Pull cable up laterally to shoulder height. Continuous tension.",
                        sets = "4 Sets x 15, 15, 12, 12 Reps",
                        trackingPath = "raise"
                    ),
                    WorkoutExercise(
                        name = "Tricep Overhead Rope Press",
                        focus = "Focus: Tricep Definition",
                        instructions = "Pull outward at the end of extension, carving deep long-head striations.",
                        sets = "3 Sets x 15 Reps",
                        trackingPath = "press"
                    )
                )
            )
            1 -> DayWorkout(
                title = "Tuesday - High Density Pull",
                focus = "Lat Striations & Core",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Close Grip Underhand Pulldowns",
                        focus = "Focus: Lower Lats & Biceps",
                        instructions = "Pull down towards bottom chest, squeezing lats down to your tailbone.",
                        sets = "4 Sets x 12, 12, 10, 10 Reps",
                        trackingPath = "pulldown"
                    ),
                    WorkoutExercise(
                        name = "Cable Seated Rows",
                        focus = "Focus: Mid Back Detail",
                        instructions = "Using V-bar. Pull back to lower abdomen, hold contraction. Control stretch.",
                        sets = "3 Sets x 12 Reps",
                        trackingPath = "press"
                    )
                )
            )
            2 -> DayWorkout(
                title = "Wednesday - Quad Sweep & Conditioning",
                focus = "Caloric Expenditure Leg Day",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Goblet Squats (Tempo)",
                        focus = "Focus: Constant Quad Load",
                        instructions = "Hold heavy dumbbell at chest. 3 seconds down, 1 second hold at bottom, explode up.",
                        sets = "4 Sets x 15, 15, 12, 12 Reps",
                        trackingPath = "squat"
                    ),
                    WorkoutExercise(
                        name = "Dumbbell Walking Lunges",
                        focus = "Focus: Posterior Conditioning",
                        instructions = "Step forward, lowering knee to 1 inch off the ground. Drive through front leg.",
                        sets = "3 Sets x 24 Steps Total",
                        trackingPath = "squat"
                    )
                )
            )
            3 -> DayWorkout(
                title = "Thursday - Active Recovery & HIIT",
                focus = "Fat Oxidation",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Treadmill Intervals (HIIT)",
                        focus = "Focus: Caloric Burn",
                        instructions = "Sprint 30 seconds at 10 mph, walk 60 seconds at 3 mph. Repeat.",
                        sets = "12 Rounds x 15 Mins",
                        trackingPath = "squat"
                    )
                )
            )
            4 -> DayWorkout(
                title = "Friday - Deficit Focus Upper",
                focus = "Upper Pec & Shoulder Conditioning",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Low Incline Flyes (Cables)",
                        focus = "Focus: Upper Chest Separation",
                        instructions = "Cables pull inward and up. Keep chest flared, focus entirely on fiber contractions.",
                        sets = "4 Sets x 15 Reps",
                        trackingPath = "raise"
                    ),
                    WorkoutExercise(
                        name = "Machine Shoulder Press",
                        focus = "Focus: Shoulder Roundness",
                        instructions = "Press vertically, focusing effort onto outer shoulders, avoiding tricep dominance.",
                        sets = "3 Sets x 12 Reps",
                        trackingPath = "press"
                    )
                )
            )
            5 -> DayWorkout(
                title = "Saturday - Peripheral Pump",
                focus = "Arm Striations & Side Delts",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Dumbbell Lateral Raise (Giant Sets)",
                        focus = "Focus: Delt Separation",
                        instructions = "Perform lateral raises, drop weight, do 10 more reps immediately.",
                        sets = "3 Sets x 10+10 Reps",
                        trackingPath = "raise"
                    ),
                    WorkoutExercise(
                        name = "Bench Dips (Bodyweight)",
                        focus = "Focus: Tricep Burnout",
                        instructions = "Keep back close to bench. Dip deep and contract hard at top lock-out.",
                        sets = "3 Sets x Failure",
                        trackingPath = "squat"
                    )
                )
            )
            else -> DayWorkout(
                title = "Sunday - Steady Cardio",
                focus = "Active Recovery Recovery",
                exercises = listOf(
                    WorkoutExercise(
                        name = "Elliptical Steady Burn",
                        focus = "Focus: Active Lipolysis",
                        instructions = "Steady fat-burning pace on Elliptical. Keep heart rate around 125 bpm.",
                        sets = "1 Session x 45 Mins",
                        trackingPath = "squat"
                    )
                )
            )
        }
    }
}
