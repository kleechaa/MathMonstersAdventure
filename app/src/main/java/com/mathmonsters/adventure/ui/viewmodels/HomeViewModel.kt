package com.mathmonsters.adventure.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mathmonsters.adventure.data.models.Player
import com.mathmonsters.adventure.data.repository.GameRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

/**
 * ViewModel for the home screen
 */
class HomeViewModel(private val repository: GameRepository) : ViewModel() {
    
    private val _currentPlayer = MutableStateFlow<Player?>(null)
    val currentPlayer: StateFlow<Player?> = _currentPlayer.asStateFlow()
    
    private val _allPlayers = MutableStateFlow<List<Player>>(emptyList())
    val allPlayers: StateFlow<List<Player>> = _allPlayers.asStateFlow()
    
    init {
        loadPlayers()
    }
    
    private fun loadPlayers() {
        viewModelScope.launch {
            repository.getAllPlayers().collect { players ->
                _allPlayers.value = players
                if (_currentPlayer.value == null && players.isNotEmpty()) {
                    _currentPlayer.value = players.first()
                }
            }
        }
    }
    
    fun selectPlayer(player: Player) {
        _currentPlayer.value = player
        viewModelScope.launch {
            repository.updatePlayer(player.copy(lastPlayedAt = System.currentTimeMillis()))
        }
    }
    
    fun createPlayer(name: String, age: Int) {
        viewModelScope.launch {
            val newPlayer = Player(
                name = name,
                age = age
            )
            val playerId = repository.createPlayer(newPlayer)
            // Reload to get the new player with ID
            loadPlayers()
        }
    }
}
