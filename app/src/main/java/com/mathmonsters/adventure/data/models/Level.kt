package com.mathmonsters.adventure.data.models

/**
 * Represents a mini-game type
 */
enum class MiniGameType {
    NUMBER_SORTING,     // Number Sorting Waterfall
    MONSTER_SNACK,      // Monster Snack Factory
    SHAPE_DETECTIVE,    // Shape Detective
    TIMES_TOWER_RUN,    // Times Tower Run
    PATTERN_PIRATES,    // Pattern Pirates
    TREASURE_PATH       // Treasure Path Word Problems
}

/**
 * Represents a game level
 */
data class Level(
    val id: String,
    val regionId: String,
    val levelNumber: Int,
    val miniGameType: MiniGameType,
    val difficulty: Int = 1, // 1-3
    val title: String,
    val instructions: String,
    val requiredStars: Int = 0 // Stars needed to unlock this level
)
