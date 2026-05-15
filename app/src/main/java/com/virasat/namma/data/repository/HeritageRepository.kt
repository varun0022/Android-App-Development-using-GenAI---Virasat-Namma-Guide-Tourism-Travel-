package com.virasat.namma.data.repository

import com.virasat.namma.data.model.HeritageSite
import kotlinx.coroutines.flow.Flow

interface HeritageRepository {
    fun getAllSites(): Flow<List<HeritageSite>>
    fun getVisitedSites(): Flow<List<HeritageSite>>
    suspend fun getSiteById(id: String): HeritageSite?
    suspend fun markAsVisited(id: String)
    suspend fun unlockFact(id: String)
    fun getSiteByIdFlow(id: String): Flow<HeritageSite?>
    suspend fun loadSitesFromJson()
    fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double
    fun getSitesWithinRadius(
        allSites: List<HeritageSite>,
        userLat: Double,
        userLon: Double,
        radiusKm: Double
    ): List<Pair<HeritageSite, Double>>
}
