package com.mathmonsters.adventure.domain.usecases

import com.mathmonsters.adventure.data.models.PerformanceMetrics
import com.mathmonsters.adventure.data.repository.GameRepository
import kotlinx.coroutines.flow.first

/**
 * Adaptive difficulty system that adjusts game difficulty based on player performance
 */
class AdaptiveDifficultyUseCase(private val repository: GameRepository) {

    /**
     * Calculate the appropriate difficulty level (1-3) for a player in a specific skill category
     */
    suspend fun calculateDifficulty(playerId: Int, skillCategory: String): Int {
        val metrics = repository.getMetricsByCategory(playerId, skillCategory).first()
        
        return if (metrics == null) {
            // New player or new category - start at difficulty 1
            initializeMetrics(playerId, skillCategory)
            1
        } else {
            adjustDifficulty(metrics)
        }
    }

    /**
     * Update performance metrics after a level is completed
     */
    suspend fun updatePerformance(
        playerId: Int,
        skillCategory: String,
        responseTime: Long,
        isCorrect: Boolean,
        currentDifficulty: Int
    ) {
        val metrics = repository.getMetricsByCategory(playerId, skillCategory).first()
        
        if (metrics == null) {
            // Create new metrics
            val newMetrics = PerformanceMetrics(
                playerId = playerId,
                skillCategory = skillCategory,
                averageResponseTime = responseTime,
                accuracyRate = if (isCorrect) 1f else 0f,
                currentDifficulty = currentDifficulty,
                totalAttempts = 1,
                correctAnswers = if (isCorrect) 1 else 0
            )
            repository.insertMetrics(newMetrics)
        } else {
            // Update existing metrics
            val newTotalAttempts = metrics.totalAttempts + 1
            val newCorrectAnswers = metrics.correctAnswers + if (isCorrect) 1 else 0
            val newAccuracy = newCorrectAnswers.toFloat() / newTotalAttempts
            
            // Exponential moving average for response time
            val alpha = 0.3f // Weight for new observation
            val newAvgTime = (alpha * responseTime + (1 - alpha) * metrics.averageResponseTime).toLong()
            
            val updatedMetrics = metrics.copy(
                averageResponseTime = newAvgTime,
                accuracyRate = newAccuracy,
                totalAttempts = newTotalAttempts,
                correctAnswers = newCorrectAnswers,
                currentDifficulty = adjustDifficulty(metrics.copy(accuracyRate = newAccuracy)),
                updatedAt = System.currentTimeMillis()
            )
            
            repository.updateMetrics(updatedMetrics)
        }
    }

    /**
     * Determine if difficulty should be adjusted based on performance
     */
    private fun adjustDifficulty(metrics: PerformanceMetrics): Int {
        val accuracy = metrics.accuracyRate
        val attempts = metrics.totalAttempts
        val currentDiff = metrics.currentDifficulty
        
        // Need at least 5 attempts before adjusting
        if (attempts < 5) return currentDiff
        
        return when {
            // Increase difficulty if accuracy > 85% and fast response
            accuracy > 0.85f && metrics.averageResponseTime < 3000 && currentDiff < 3 -> {
                currentDiff + 1
            }
            // Decrease difficulty if accuracy < 50% or very slow
            accuracy < 0.5f || metrics.averageResponseTime > 10000 && currentDiff > 1 -> {
                currentDiff - 1
            }
            // Keep current difficulty
            else -> currentDiff
        }
    }

    /**
     * Initialize metrics for a new skill category
     */
    private suspend fun initializeMetrics(playerId: Int, skillCategory: String) {
        val metrics = PerformanceMetrics(
            playerId = playerId,
            skillCategory = skillCategory,
            averageResponseTime = 5000, // Default 5 seconds
            accuracyRate = 0.5f,
            currentDifficulty = 1,
            totalAttempts = 0,
            correctAnswers = 0
        )
        repository.insertMetrics(metrics)
    }

    /**
     * Get performance summary for parent dashboard
     */
    suspend fun getPerformanceSummary(playerId: Int): Map<String, PerformanceMetrics> {
        val metricsList = repository.getPlayerMetrics(playerId).first()
        return metricsList.associateBy { it.skillCategory }
    }
}
