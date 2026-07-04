package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "workout_log")
data class WorkoutLog(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val workoutDayIndex: Int, // 0 to 6 (Monday to Sunday)
    val exerciseName: String,
    val completed: Boolean = true
)
