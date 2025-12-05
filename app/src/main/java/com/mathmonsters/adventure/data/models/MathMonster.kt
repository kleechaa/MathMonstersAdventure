package com.mathmonsters.adventure.data.models

/**
 * Represents a Math Monster character
 */
data class MathMonster(
    val id: String,
    val name: String,
    val description: String,
    val personality: String,
    val specialty: String,
    val colorPrimary: String,
    val colorSecondary: String,
    val isUnlocked: Boolean = false
)

/**
 * Available Math Monsters
 */
object MathMonsters {
    val DIGIT = MathMonster(
        id = "digit",
        name = "Digit the Dragon",
        description = "A silly, clumsy dragon who loves counting everything!",
        personality = "Playful and curious",
        specialty = "Counting and Number Recognition",
        colorPrimary = "#FF6B6B",
        colorSecondary = "#FFD93D",
        isUnlocked = true
    )

    val SHAPELETTE = MathMonster(
        id = "shapelette",
        name = "Shapelette",
        description = "A geometric fairy who loves order and symmetry.",
        personality = "Organized and graceful",
        specialty = "Shapes and Geometry",
        colorPrimary = "#A8E6CF",
        colorSecondary = "#FFD3B6"
    )

    val MINUS_MOOSE = MathMonster(
        id = "minus_moose",
        name = "Minus Moose",
        description = "A sleepy creature who's always losing things.",
        personality = "Calm and forgetful",
        specialty = "Subtraction",
        colorPrimary = "#DDA0DD",
        colorSecondary = "#E6B0AA"
    )

    val CAPTAIN_MULTIPLY = MathMonster(
        id = "captain_multiply",
        name = "Captain Multiply",
        description = "A pirate who multiplies treasures!",
        personality = "Adventurous and bold",
        specialty = "Multiplication",
        colorPrimary = "#FF8C94",
        colorSecondary = "#FFAAA6"
    )

    val BRAINY_BLOB = MathMonster(
        id = "brainy_blob",
        name = "Brainy Blob",
        description = "A puzzle expert who sees patterns everywhere.",
        personality = "Intelligent and quirky",
        specialty = "Logic and Patterns",
        colorPrimary = "#6C5CE7",
        colorSecondary = "#A29BFE"
    )

    val ALL_MONSTERS = listOf(
        DIGIT,
        SHAPELETTE,
        MINUS_MOOSE,
        CAPTAIN_MULTIPLY,
        BRAINY_BLOB
    )
}
