package com.mathmonsters.adventure.data.models

/**
 * Represents a game region/world
 */
data class Region(
    val id: String,
    val name: String,
    val description: String,
    val skillCategory: String,
    val guardianMonster: String,
    val colorTheme: String,
    val isUnlocked: Boolean = false,
    val totalLevels: Int,
    val requiredStars: Int = 0
)

/**
 * Available regions in the game
 */
object Regions {
    val COUNT_FOREST = Region(
        id = "count_forest",
        name = "Count Forest",
        description = "Learn counting and number recognition",
        skillCategory = "counting",
        guardianMonster = "Digit the Dragon",
        colorTheme = "#4CAF50",
        isUnlocked = true,
        totalLevels = 15,
        requiredStars = 0
    )

    val SHAPE_CANYON = Region(
        id = "shape_canyon",
        name = "Shape Canyon",
        description = "Explore geometry and shapes",
        skillCategory = "shapes",
        guardianMonster = "Shapelette",
        colorTheme = "#FF9800",
        isUnlocked = false,
        totalLevels = 15,
        requiredStars = 10
    )

    val MINUS_MARSH = Region(
        id = "minus_marsh",
        name = "Minus Marsh",
        description = "Master subtraction",
        skillCategory = "subtraction",
        guardianMonster = "Minus Moose",
        colorTheme = "#9C27B0",
        isUnlocked = false,
        totalLevels = 20,
        requiredStars = 25
    )

    val PLUS_PRAIRIE = Region(
        id = "plus_prairie",
        name = "Plus Prairie",
        description = "Practice addition",
        skillCategory = "addition",
        guardianMonster = "Plus Panda",
        colorTheme = "#2196F3",
        isUnlocked = false,
        totalLevels = 20,
        requiredStars = 45
    )

    val TIMES_TOWER = Region(
        id = "times_tower",
        name = "Times Tower",
        description = "Climb the multiplication tower",
        skillCategory = "multiplication",
        guardianMonster = "Captain Multiply",
        colorTheme = "#F44336",
        isUnlocked = false,
        totalLevels = 25,
        requiredStars = 70
    )

    val LOGIC_LAGOON = Region(
        id = "logic_lagoon",
        name = "Logic Lagoon",
        description = "Solve patterns and sequences",
        skillCategory = "patterns",
        guardianMonster = "Brainy Blob",
        colorTheme = "#00BCD4",
        isUnlocked = false,
        totalLevels = 20,
        requiredStars = 95
    )

    val BOSS_MOUNTAIN = Region(
        id = "boss_mountain",
        name = "Boss Mountain",
        description = "Face the ultimate challenge",
        skillCategory = "mixed",
        guardianMonster = "Chaos Cloud",
        colorTheme = "#607D8B",
        isUnlocked = false,
        totalLevels = 10,
        requiredStars = 120
    )

    val ALL_REGIONS = listOf(
        COUNT_FOREST,
        SHAPE_CANYON,
        MINUS_MARSH,
        PLUS_PRAIRIE,
        TIMES_TOWER,
        LOGIC_LAGOON,
        BOSS_MOUNTAIN
    )
}
