package com.mathmonsters.adventure.domain.models

/**
 * Game question model for mini-games
 */
sealed class GameQuestion {
    abstract val difficulty: Int
    abstract val skillCategory: String
}

/**
 * Number sorting question
 */
data class NumberSortingQuestion(
    override val difficulty: Int,
    override val skillCategory: String = "counting",
    val numbers: List<Int>,
    val sortType: SortType
) : GameQuestion()

enum class SortType {
    ASCENDING,
    DESCENDING,
    ODD_EVEN,
    GREATER_THAN,
    LESS_THAN
}

/**
 * Addition/Subtraction question
 */
data class ArithmeticQuestion(
    override val difficulty: Int,
    override val skillCategory: String,
    val operand1: Int,
    val operand2: Int,
    val operation: Operation,
    val useVisuals: Boolean = false
) : GameQuestion()

enum class Operation {
    ADD,
    SUBTRACT,
    MULTIPLY
}

/**
 * Shape recognition question
 */
data class ShapeQuestion(
    override val difficulty: Int,
    override val skillCategory: String = "shapes",
    val targetShape: Shape,
    val distractorShapes: List<Shape>,
    val sceneDescription: String
) : GameQuestion()

enum class Shape {
    CIRCLE,
    SQUARE,
    TRIANGLE,
    RECTANGLE,
    PENTAGON,
    HEXAGON,
    STAR,
    HEART
}

/**
 * Pattern completion question
 */
data class PatternQuestion(
    override val difficulty: Int,
    override val skillCategory: String = "patterns",
    val pattern: List<String>,
    val missingIndex: Int,
    val options: List<String>
) : GameQuestion()

/**
 * Word problem question
 */
data class WordProblemQuestion(
    override val difficulty: Int,
    override val skillCategory: String,
    val story: String,
    val question: String,
    val correctAnswer: Int,
    val options: List<Int>
) : GameQuestion()

/**
 * Multiplication tower question
 */
data class MultiplicationQuestion(
    override val difficulty: Int,
    override val skillCategory: String = "multiplication",
    val multiplicand: Int,
    val multiplier: Int,
    val options: List<Int>
) : GameQuestion()
