package com.mathmonsters.adventure.data.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Represents unlocked cosmetic items
 */
@Entity(
    tableName = "cosmetics",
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
data class Cosmetic(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val playerId: Int,
    val itemId: String, // e.g., "hat_pirate", "color_blue"
    val itemType: String, // "hat", "costume", "color", "sticker"
    val itemName: String,
    val isEquipped: Boolean = false,
    val unlockedAt: Long = System.currentTimeMillis()
)
