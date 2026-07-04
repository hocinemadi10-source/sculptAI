package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "scan_history")
data class ScanHistory(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val timestamp: Long = System.currentTimeMillis(),
    val lateralDelts: Float,  // Deficit: e.g. -15.0f for -15%
    val upperChest: Float,    // Deficit: e.g. -10.0f for -10%
    val lats: Float,          // e.g. +5.0f (developed)
    val quads: Float,         // e.g. +12.0f (developed)
    val triceps: Float,       // e.g. -8.0f (deficit)
    val goal: String          // "BULKING" or "CUTTING"
)
