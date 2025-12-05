package com.mathmonsters.adventure.domain.usecases

import com.mathmonsters.adventure.domain.models.*
import kotlin.random.Random

/**
 * Generates questions for different mini-games based on difficulty
 */
class QuestionGeneratorUseCase {

    /**
     * Generate number sorting question
     */
    fun generateNumberSortingQuestion(difficulty: Int): NumberSortingQuestion {
        val count = when (difficulty) {
            1 -> 5
            2 -> 8
            3 -> 12
            else -> 5
        }
        
        val maxNumber = when (difficulty) {
            1 -> 10
            2 -> 20
            3 -> 50
            else -> 10
        }
        
        val numbers = List(count) { Random.nextInt(1, maxNumber + 1) }
        val sortType = SortType.values().random()
        
        return NumberSortingQuestion(difficulty, "counting", numbers, sortType)
    }

    /**
     * Generate arithmetic question (addition/subtraction)
     */
    fun generateArithmeticQuestion(difficulty: Int, operation: Operation): ArithmeticQuestion {
        val range = when (difficulty) {
            1 -> 1..10
            2 -> 1..20
            3 -> 1..50
            else -> 1..10
        }
        
        val operand1 = Random.nextInt(range.first, range.last + 1)
        val operand2 = Random.nextInt(range.first, range.last + 1)
        
        // Ensure subtraction doesn't result in negative numbers
        val (num1, num2) = if (operation == Operation.SUBTRACT && operand1 < operand2) {
            operand2 to operand1
        } else {
            operand1 to operand2
        }
        
        val skillCategory = when (operation) {
            Operation.ADD -> "addition"
            Operation.SUBTRACT -> "subtraction"
            Operation.MULTIPLY -> "multiplication"
        }
        
        return ArithmeticQuestion(
            difficulty = difficulty,
            skillCategory = skillCategory,
            operand1 = num1,
            operand2 = num2,
            operation = operation,
            useVisuals = difficulty == 1
        )
    }

    /**
     * Generate shape recognition question
     */
    fun generateShapeQuestion(difficulty: Int): ShapeQuestion {
        val targetShape = Shape.values().random()
        
        val distractorCount = when (difficulty) {
            1 -> 2
            2 -> 4
            3 -> 6
            else -> 2
        }
        
        val distractors = Shape.values()
            .filter { it != targetShape }
            .shuffled()
            .take(distractorCount)
        
        val sceneDescription = "Find all ${targetShape.name.lowercase()} shapes in the scene!"
        
        return ShapeQuestion(difficulty, "shapes", targetShape, distractors, sceneDescription)
    }

    /**
     * Generate pattern completion question
     */
    fun generatePatternQuestion(difficulty: Int): PatternQuestion {
        val patternTypes = listOf("AB", "AAB", "ABC", "AABB", "ABCD")
        val selectedPattern = when (difficulty) {
            1 -> patternTypes[0] // AB
            2 -> patternTypes.take(3).random() // AB, AAB, ABC
            3 -> patternTypes.random() // Any pattern
            else -> patternTypes[0]
        }
        
        val elements = listOf("🔴", "🔵", "🟢", "🟡", "🟣", "🟠")
        val patternElements = mutableListOf<String>()
        
        // Create pattern
        val mapping = selectedPattern.toCharArray().distinct().associateWith { elements.random() }
        val fullPattern = List(6) { i ->
            mapping[selectedPattern[i % selectedPattern.length]]!!
        }
        
        val missingIndex = Random.nextInt(fullPattern.size)
        val correctAnswer = fullPattern[missingIndex]
        
        val options = listOf(correctAnswer) + elements.filter { it != correctAnswer }.shuffled().take(2)
        
        return PatternQuestion(
            difficulty = difficulty,
            skillCategory = "patterns",
            pattern = fullPattern.mapIndexed { index, s -> if (index == missingIndex) "?" else s },
            missingIndex = missingIndex,
            options = options.shuffled()
        )
    }

    /**
     * Generate word problem question
     */
    fun generateWordProblemQuestion(difficulty: Int): WordProblemQuestion {
        val templates = listOf(
            Template("Sam has {0} apples. He finds {1} more. How many does he have?", Operation.ADD),
            Template("There are {0} birds. {1} fly away. How many are left?", Operation.SUBTRACT),
            Template("Lisa has {0} cookies. She gets {1} times more. How many does she have?", Operation.MULTIPLY)
        )
        
        val template = templates.random()
        
        val range = when (difficulty) {
            1 -> 1..10
            2 -> 5..20
            3 -> 10..50
            else -> 1..10
        }
        
        val num1 = Random.nextInt(range.first, range.last + 1)
        val num2 = Random.nextInt(range.first, minOf(range.last + 1, 10))
        
        val correctAnswer = when (template.operation) {
            Operation.ADD -> num1 + num2
            Operation.SUBTRACT -> num1 - num2
            Operation.MULTIPLY -> num1 * num2
        }
        
        val story = template.text.replace("{0}", num1.toString()).replace("{1}", num2.toString())
        
        // Generate wrong options
        val options = mutableListOf(correctAnswer)
        while (options.size < 4) {
            val wrongAnswer = correctAnswer + Random.nextInt(-5, 6)
            if (wrongAnswer > 0 && wrongAnswer !in options) {
                options.add(wrongAnswer)
            }
        }
        
        return WordProblemQuestion(
            difficulty = difficulty,
            skillCategory = "word_problems",
            story = story,
            question = "What is the answer?",
            correctAnswer = correctAnswer,
            options = options.shuffled()
        )
    }

    /**
     * Generate multiplication question
     */
    fun generateMultiplicationQuestion(difficulty: Int): MultiplicationQuestion {
        val multiplicand = when (difficulty) {
            1 -> Random.nextInt(1, 6) // 1-5
            2 -> Random.nextInt(2, 11) // 2-10
            3 -> Random.nextInt(5, 13) // 5-12
            else -> Random.nextInt(1, 6)
        }
        
        val multiplier = when (difficulty) {
            1 -> Random.nextInt(1, 6)
            2 -> Random.nextInt(2, 11)
            3 -> Random.nextInt(2, 13)
            else -> Random.nextInt(1, 6)
        }
        
        val correctAnswer = multiplicand * multiplier
        
        // Generate options
        val options = mutableListOf(correctAnswer)
        while (options.size < 4) {
            val wrongAnswer = correctAnswer + Random.nextInt(-10, 11)
            if (wrongAnswer > 0 && wrongAnswer !in options) {
                options.add(wrongAnswer)
            }
        }
        
        return MultiplicationQuestion(
            difficulty = difficulty,
            skillCategory = "multiplication",
            multiplicand = multiplicand,
            multiplier = multiplier,
            options = options.shuffled()
        )
    }
}

private data class Template(val text: String, val operation: Operation)
