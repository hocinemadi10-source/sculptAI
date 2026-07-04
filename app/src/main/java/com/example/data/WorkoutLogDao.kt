package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutLogDao {
    @Query("SELECT * FROM workout_log ORDER BY timestamp DESC")
    fun getAllWorkoutLogs(): Flow<List<WorkoutLog>>

    @Query("SELECT * FROM workout_log WHERE workoutDayIndex = :dayIndex")
    fun getLogsForDay(dayIndex: Int): Flow<List<WorkoutLog>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkoutLog(log: WorkoutLog): Long

    @Query("DELETE FROM workout_log WHERE workoutDayIndex = :dayIndex AND exerciseName = :exerciseName")
    suspend fun deleteWorkoutLog(dayIndex: Int, exerciseName: String)

    @Query("DELETE FROM workout_log")
    suspend fun clearWorkoutLogs()
}
