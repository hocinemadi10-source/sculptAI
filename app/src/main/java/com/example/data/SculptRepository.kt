package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

class SculptRepository(
    private val scanHistoryDao: ScanHistoryDao,
    private val workoutLogDao: WorkoutLogDao
) {
    val allScans: Flow<List<ScanHistory>> = scanHistoryDao.getAllScans()
    val latestScan: Flow<ScanHistory?> = scanHistoryDao.getLatestScan()
    val allWorkoutLogs: Flow<List<WorkoutLog>> = workoutLogDao.getAllWorkoutLogs()

    fun getLogsForDay(dayIndex: Int): Flow<List<WorkoutLog>> = workoutLogDao.getLogsForDay(dayIndex)

    suspend fun insertScan(scan: ScanHistory): Long {
        return scanHistoryDao.insertScan(scan)
    }

    suspend fun logWorkoutExercise(dayIndex: Int, exerciseName: String, completed: Boolean) {
        if (completed) {
            workoutLogDao.insertWorkoutLog(
                WorkoutLog(workoutDayIndex = dayIndex, exerciseName = exerciseName)
            )
        } else {
            workoutLogDao.deleteWorkoutLog(dayIndex, exerciseName)
        }
    }

    suspend fun clearAllData() {
        scanHistoryDao.clearScans()
        workoutLogDao.clearWorkoutLogs()
    }

    suspend fun seedInitialDataIfEmpty() {
        val latest = latestScan.firstOrNull()
        if (latest == null) {
            // Seed a default scan representing the initial deficits from the product specification
            scanHistoryDao.insertScan(
                ScanHistory(
                    lateralDelts = -15.0f,  // -15% Volume Lateral Delts
                    upperChest = -10.0f,    // -10% Chest Upper
                    lats = 5.0f,            // Developed
                    quads = 12.0f,          // Developed
                    triceps = -5.0f,        // Slight deficit
                    goal = "BULKING"        // Default goal: Bulk Phase
                )
            )
        }
    }
}
