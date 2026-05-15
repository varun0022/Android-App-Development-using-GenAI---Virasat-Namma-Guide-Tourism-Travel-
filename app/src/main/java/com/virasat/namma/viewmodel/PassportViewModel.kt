package com.virasat.namma.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.virasat.namma.data.local.VisitRecord
import com.virasat.namma.data.repository.PassportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PassportViewModel @Inject constructor(
    private val repository: PassportRepository
) : ViewModel() {

    private val _visitedSites = MutableStateFlow<List<VisitRecord>>(emptyList())
    val visitedSites: StateFlow<List<VisitRecord>> = _visitedSites.asStateFlow()

    init {
        viewModelScope.launch {
            repository.allVisits.collect { visits ->
                _visitedSites.value = visits
            }
        }
    }

    fun checkIn(siteId: String, siteName: String, isUnlocked: Boolean = false) {
        viewModelScope.launch {
            if (!repository.isAlreadyVisited(siteId)) {
                repository.saveVisit(siteId, siteName, isUnlocked)
            }
        }
    }

    suspend fun isAlreadyVisited(siteId: String) = repository.isAlreadyVisited(siteId)
}
