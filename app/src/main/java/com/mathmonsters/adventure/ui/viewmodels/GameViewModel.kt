package com.mathmonsters.adventure.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mathmonsters.adventure.data.repository.GameRepository
import com.mathmonsters.adventure.domain.models.*
import com.mathmonsters.adventure.domain.usecases.AdaptiveDifficultyUseCase
import com.mathmonsters.adventure.domain.usecases.ProgressionUseCase
import com.mathmonsters.adventure.domain.usecases.QuestionGeneratorUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class GameState {
    object Loading : GameState()
    data class Playing(
        val question: GameQuestion,
        val questionNumber: Int,
        val totalQuestions: Int,
        val correctAnswers: Int,
        val timeStarted: Long
    ) : GameState()
    data class Completed(
        val correctAnswers: Int,
        val totalQuestions: Int,
        val stars: Int,
        val coinsEarned: Int,
        val timeTaken: Long
    ) : GameState()
}

class GameViewModel(
    private val repository: GameRepository,
    private val adaptiveDifficultyUseCase: AdaptiveDifficultyUseCase,
    private val progressionUseCase: ProgressionUseCase,
    private val questionGenerator: QuestionGeneratorUseCase
) : ViewModel() {
    
    private val _gameState = MutableStateFlow<GameState>(GameState.Loading)
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()
    
    private var playerId: Int = 0
    private var regionId: String = ""
    private var levelId: String = ""
    private var skillCategory: String = ""
    private var difficulty: Int = 1
    private var currentQuestionIndex = 0
    private val totalQuestions = 5
    private var correctAnswersCount = 0
    private var gameStartTime = 0L
    private var questionStartTime = 0L
    
    fun startGame(
        playerId: Int,
        regionId: String,
        levelId: String,
        skillCategory: String
    ) {
        this.playerId = playerId
        this.regionId = regionId
        this.levelId = levelId
        this.skillCategory = skillCategory
        
        viewModelScope.launch {
            difficulty = adaptiveDifficultyUseCase.calculateDifficulty(playerId, skillCategory)
            gameStartTime = System.currentTimeMillis()
            currentQuestionIndex = 0
            correctAnswersCount = 0
            loadNextQuestion()
        }
    }
    
    private fun loadNextQuestion() {
        questionStartTime = System.currentTimeMillis()
        
        val question = when (skillCategory) {
            "counting" -> questionGenerator.generateNumberSortingQuestion(difficulty)
            "addition" -> questionGenerator.generateArithmeticQuestion(difficulty, Operation.ADD)
            "subtraction" -> questionGenerator.generateArithmeticQuestion(difficulty, Operation.SUBTRACT)
            "multiplication" -> questionGenerator.generateMultiplicationQuestion(difficulty)
            "shapes" -> questionGenerator.generateShapeQuestion(difficulty)
            "patterns" -> questionGenerator.generatePatternQuestion(difficulty)
            else -> questionGenerator.generateArithmeticQuestion(difficulty, Operation.ADD)
        }
        
        _gameState.value = GameState.Playing(
            question = question,
            questionNumber = currentQuestionIndex + 1,
            totalQuestions = totalQuestions,
            correctAnswers = correctAnswersCount,
            timeStarted = questionStartTime
        )
    }
    
    fun submitAnswer(isCorrect: Boolean) {
        viewModelScope.launch {
            val responseTime = System.currentTimeMillis() - questionStartTime
            
            // Update performance metrics
            adaptiveDifficultyUseCase.updatePerformance(
                playerId = playerId,
                skillCategory = skillCategory,
                responseTime = responseTime,
                isCorrect = isCorrect,
                currentDifficulty = difficulty
            )
            
            if (isCorrect) {
                correctAnswersCount++
            }
            
            currentQuestionIndex++
            
            if (currentQuestionIndex >= totalQuestions) {
                completeGame()
            } else {
                loadNextQuestion()
            }
        }
    }
    
    private fun completeGame() {
        viewModelScope.launch {
            val totalTime = System.currentTimeMillis() - gameStartTime
            val accuracyRate = correctAnswersCount.toFloat() / totalQuestions
            
            // Calculate stars (1-3)
            val stars = when {
                accuracyRate >= 0.9f -> 3
                accuracyRate >= 0.7f -> 2
                accuracyRate >= 0.5f -> 1
                else -> 0
            }
            
            // Save progress
            val result = progressionUseCase.completeLevel(
                playerId = playerId,
                regionId = regionId,
                levelId = levelId,
                stars = stars,
                timeTaken = totalTime
            )
            
            _gameState.value = GameState.Completed(
                correctAnswers = correctAnswersCount,
                totalQuestions = totalQuestions,
                stars = stars,
                coinsEarned = result.coinsEarned,
                timeTaken = totalTime
            )
        }
    }
}
