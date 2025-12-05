package com.mathmonsters.adventure.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.mathmonsters.adventure.data.models.Cosmetic
import com.mathmonsters.adventure.data.models.PerformanceMetrics
import com.mathmonsters.adventure.data.models.Player
import com.mathmonsters.adventure.data.models.PlayerProgress

@Database(
    entities = [
        Player::class,
        PlayerProgress::class,
        PerformanceMetrics::class,
        Cosmetic::class
    ],
    version = 1,
    exportSchema = false
)
abstract class GameDatabase : RoomDatabase() {
    abstract fun playerDao(): PlayerDao
    abstract fun playerProgressDao(): PlayerProgressDao
    abstract fun performanceMetricsDao(): PerformanceMetricsDao
    abstract fun cosmeticDao(): CosmeticDao

    companion object {
        @Volatile
        private var INSTANCE: GameDatabase? = null

        fun getDatabase(context: Context): GameDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    GameDatabase::class.java,
                    "math_monsters_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
