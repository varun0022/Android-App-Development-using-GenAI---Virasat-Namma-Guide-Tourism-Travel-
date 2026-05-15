package com.virasat.namma.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.virasat.namma.data.model.HeritageSite
import com.virasat.namma.data.repository.HeritageRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HeritageViewModel @Inject constructor(
    private val repository: HeritageRepository
) : ViewModel() {

    // User simulated location (e.g., near Hassan)
    private val userLat = 13.0067
    private val userLon = 76.1004

    private val _discoveryRadius = MutableStateFlow(20.0) // Default 20km
    val discoveryRadius: StateFlow<Double> = _discoveryRadius.asStateFlow()

    val allSites: StateFlow<List<HeritageSite>> = repository.getAllSites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    
    val visitedSites: StateFlow<List<HeritageSite>> = repository.getVisitedSites()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val filteredSites: StateFlow<List<Pair<HeritageSite, Double>>> = combine(allSites, _discoveryRadius) { sites, radius ->
        repository.getSitesWithinRadius(sites, userLat, userLon, radius)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch {
            repository.loadSitesFromJson()
        }
    }

    fun setDiscoveryRadius(radius: Double) {
        _discoveryRadius.value = radius
    }

    fun markAsVisited(id: String) {
        viewModelScope.launch {
            repository.markAsVisited(id)
        }
    }

    fun unlockFact(id: String) {
        viewModelScope.launch {
            repository.unlockFact(id)
        }
    }

    fun getSiteById(id: String) = repository.getSiteByIdFlow(id)
}
