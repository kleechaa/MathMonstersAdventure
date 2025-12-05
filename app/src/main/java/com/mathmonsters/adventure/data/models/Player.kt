package com.mathmonsters.adventure.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Represents a player profile in the game
 */
@Entity(tableName = "players")
data class Player(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val age: Int,
    val avatarMonster: String = "Digit", // Default monster
    val avatarColor: String = "#FF6B6B",
    val totalStars: Int = 0,
    val totalCoins: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val lastPlayedAt: Long = System.currentTimeMillis()
)
