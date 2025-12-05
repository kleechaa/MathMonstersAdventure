package com.mathmonsters.adventure.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.mathmonsters.adventure.data.models.PerformanceMetrics
import kotlinx.coroutines.flow.Flow

@Dao
interface PerformanceMetricsDao {
    @Query("SELECT * FROM performance_metrics WHERE playerId = :playerId")
    fun getPlayerMetrics(playerId: Int): Flow<List<PerformanceMetrics>>

    @Query("SELECT * FROM performance_metrics WHERE playerId = :playerId AND skillCategory = :category")
    fun getMetricsByCategory(playerId: Int, category: String): Flow<PerformanceMetrics?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMetrics(metrics: PerformanceMetrics)

    @Update
    suspend fun updateMetrics(metrics: PerformanceMetrics)

    @Query("""
        UPDATE performance_metrics 
        SET averageResponseTime = :avgTime,
            accuracyRate = :accuracy,
            currentDifficulty = :difficulty,
            totalAttempts = totalAttempts + 1,
            correctAnswers = correctAnswers + :correct,
            updatedAt = :timestamp
        WHERE playerId = :playerId AND skillCategory = :category
    """)
    suspend fun updatePerformance(
        playerId: Int,
        category: String,
        avgTime: Long,
        accuracy: Float,
        difficulty: Int,
        correct: Int,
        timestamp: Long = System.currentTimeMillis()
    )
}
