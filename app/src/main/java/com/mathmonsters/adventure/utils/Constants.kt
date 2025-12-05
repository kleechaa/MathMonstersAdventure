package com.mathmonsters.adventure.utils

/**
 * App-wide constants
 */
object Constants {
    
    // Game Settings
    const val QUESTIONS_PER_LEVEL = 5
    const val MAX_STARS = 3
    const val COINS_PER_STAR = 10
    
    // Difficulty Thresholds
    const val MIN_DIFFICULTY = 1
    const val MAX_DIFFICULTY = 3
    const val ACCURACY_THRESHOLD_INCREASE = 0.85f
    const val ACCURACY_THRESHOLD_DECREASE = 0.5f
    const val FAST_RESPONSE_TIME_MS = 3000L
    const val SLOW_RESPONSE_TIME_MS = 10000L
    const val MIN_ATTEMPTS_FOR_ADJUSTMENT = 5
    
    // Star Requirements
    const val STARS_FOR_THREE = 0.9f  // 90% accuracy
    const val STARS_FOR_TWO = 0.7f    // 70% accuracy
    const val STARS_FOR_ONE = 0.5f    // 50% accuracy
    
    // Region Unlock Requirements (cumulative stars needed)
    const val UNLOCK_COUNT_FOREST = 0      // Always unlocked
    const val UNLOCK_SHAPE_CANYON = 10
    const val UNLOCK_MINUS_MARSH = 25
    const val UNLOCK_PLUS_PRAIRIE = 45
    const val UNLOCK_TIMES_TOWER = 70
    const val UNLOCK_LOGIC_LAGOON = 95
    const val UNLOCK_BOSS_MOUNTAIN = 120
    
    // UI Constants
    const val BUTTON_HEIGHT_DP = 72
    const val BUTTON_MIN_WIDTH_DP = 200
    const val AVATAR_SIZE_LARGE_DP = 120
    const val AVATAR_SIZE_MEDIUM_DP = 80
    const val AVATAR_SIZE_SMALL_DP = 50
    
    // Animation Durations (milliseconds)
    const val FEEDBACK_DISPLAY_DURATION = 1500L
    const val SUCCESS_ANIMATION_DURATION = 2000L
    const val STAR_ANIMATION_DELAY = 300L
    
    // Database
    const val DATABASE_NAME = "math_monsters_database"
    
    // Preferences Keys
    const val PREF_CURRENT_PLAYER_ID = "current_player_id"
    const val PREF_SOUND_ENABLED = "sound_enabled"
    const val PREF_MUSIC_ENABLED = "music_enabled"
    const val PREF_VOICE_NARRATION_ENABLED = "voice_narration_enabled"
    const val PREF_CALM_MODE = "calm_mode"
    
    // Age Groups
    const val MIN_AGE = 4
    const val MAX_AGE = 10
    
    // Skill Categories
    const val SKILL_COUNTING = "counting"
    const val SKILL_SHAPES = "shapes"
    const val SKILL_ADDITION = "addition"
    const val SKILL_SUBTRACTION = "subtraction"
    const val SKILL_MULTIPLICATION = "multiplication"
    const val SKILL_PATTERNS = "patterns"
    const val SKILL_WORD_PROBLEMS = "word_problems"
    const val SKILL_MIXED = "mixed"
    
    // Error Messages
    const val ERROR_PLAYER_NOT_FOUND = "Player not found"
    const val ERROR_DATABASE = "Database error occurred"
    const val ERROR_INVALID_INPUT = "Invalid input"
    
    // Default Values
    const val DEFAULT_AVATAR_MONSTER = "Digit"
    const val DEFAULT_AVATAR_COLOR = "#FF6B6B"
    const val DEFAULT_RESPONSE_TIME = 5000L
    const val DEFAULT_ACCURACY = 0.5f
}
