package com.mathmonsters.adventure.data.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Tracks performance metrics for adaptive difficulty
 */
@Entity(
    tableName = "performance_metrics",
    foreignKeys = [
        ForeignKey(
            entity = Player::class,
            parentColumns = ["id"],
            childColumns = ["playerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("playerId")]
)
data class PerformanceMetrics(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val playerId: Int,
    val skillCategory: String, // e.g., "addition", "subtraction", "shapes"
    val averageResponseTime: Long = 0, // milliseconds
    val accuracyRate: Float = 0f, // 0.0 - 1.0
    val currentDifficulty: Int = 1, // 1-3
    val totalAttempts: Int = 0,
    val correctAnswers: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)
