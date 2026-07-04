package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ScanHistoryDao {
    @Query("SELECT * FROM scan_history ORDER BY timestamp DESC")
    fun getAllScans(): Flow<List<ScanHistory>>

    @Query("SELECT * FROM scan_history ORDER BY timestamp DESC LIMIT 1")
    fun getLatestScan(): Flow<ScanHistory?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertScan(scan: ScanHistory): Long

    @Query("DELETE FROM scan_history")
    suspend fun clearScans()
}
