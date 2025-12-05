package com.mathmonsters.adventure.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mathmonsters.adventure.data.models.Regions
import com.mathmonsters.adventure.data.repository.GameRepository
import com.mathmonsters.adventure.domain.usecases.ProgressionUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class RegionState(
    val id: String,
    val name: String,
    val description: String,
    val colorTheme: String,
    val isUnlocked: Boolean,
    val completedLevels: Int,
    val totalLevels: Int,
    val stars: Int
)

class WorldMapViewModel(
    private val repository: GameRepository,
    private val progressionUseCase: ProgressionUseCase
) : ViewModel() {
    
    private val _currentPlayerId = MutableStateFlow<Int?>(null)
    
    private val _regions = MutableStateFlow<List<RegionState>>(emptyList())
    val regions: StateFlow<List<RegionState>> = _regions.asStateFlow()
    
    fun setPlayer(playerId: Int) {
        _currentPlayerId.value = playerId
        loadRegions(playerId)
    }
    
    private fun loadRegions(playerId: Int) {
        viewModelScope.launch {
            repository.getPlayerProgress(playerId).collect { progressList ->
                val regionStates = Regions.ALL_REGIONS.map { region ->
                    val regionProgress = progressList.filter { it.regionId == region.id }
                    val completedLevels = regionProgress.count { it.completed }
                    val stars = regionProgress.sumOf { it.stars }
                    
                    val isUnlocked = if (region.id == "count_forest") {
                        true // First region always unlocked
                    } else {
                        progressionUseCase.isRegionUnlocked(playerId, region.requiredStars)
                    }
                    
                    RegionState(
                        id = region.id,
                        name = region.name,
                        description = region.description,
                        colorTheme = region.colorTheme,
                        isUnlocked = isUnlocked,
                        completedLevels = completedLevels,
                        totalLevels = region.totalLevels,
                        stars = stars
                    )
                }
                _regions.value = regionStates
            }
        }
    }
}
