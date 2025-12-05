package com.mathmonsters.adventure

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.mathmonsters.adventure.data.database.GameDatabase
import com.mathmonsters.adventure.ui.navigation.MathMonstersNavGraph
import com.mathmonsters.adventure.ui.theme.MathMonstersAdventureTheme

class MainActivity : ComponentActivity() {
    private lateinit var database: GameDatabase
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Initialize database
        database = GameDatabase.getDatabase(applicationContext)
        
        setContent {
            MathMonstersAdventureTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    MathMonstersNavGraph(
                        navController = navController,
                        database = database
                    )
                }
            }
        }
    }
}
