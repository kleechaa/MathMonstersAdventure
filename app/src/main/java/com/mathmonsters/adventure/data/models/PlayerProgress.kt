package com.mathmonsters.adventure.data.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Tracks player progress in each region and level
 */
@Entity(
    tableName = "player_progress",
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
data class PlayerProgress(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val playerId: Int,
    val regionId: String, // e.g., "count_forest"
    val levelId: String, // e.g., "level_1"
    val stars: Int = 0, // 0-3
    val attempts: Int = 0,
    val completed: Boolean = false,
    val bestTime: Long = 0, // in milliseconds
    val lastPlayedAt: Long = System.currentTimeMillis()
)
