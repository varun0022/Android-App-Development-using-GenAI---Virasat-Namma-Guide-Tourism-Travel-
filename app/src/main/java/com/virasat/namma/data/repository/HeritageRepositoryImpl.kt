package com.virasat.namma.data.repository

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.virasat.namma.R
import com.virasat.namma.data.local.HeritageDao
import com.virasat.namma.data.model.HeritageSite
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.io.InputStreamReader
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.*

@Singleton
class HeritageRepositoryImpl @Inject constructor(
    private val dao: HeritageDao,
    @ApplicationContext private val context: Context
) : HeritageRepository {

    override fun getAllSites(): Flow<List<HeritageSite>> = dao.getAllSites()
    
    override fun getVisitedSites(): Flow<List<HeritageSite>> = dao.getVisitedSites()

    override suspend fun getSiteById(id: String) = dao.getSiteById(id)

    override suspend fun markAsVisited(id: String) = dao.markAsVisited(id)

    override suspend fun unlockFact(id: String) = dao.unlockFact(id)

    override fun getSiteByIdFlow(id: String): Flow<HeritageSite?> = dao.getSiteByIdFlow(id)

    override suspend fun loadSitesFromJson() {
        try {
            val inputStream = context.resources.openRawResource(R.raw.sites)
            val reader = InputStreamReader(inputStream)
            val type = object : TypeToken<List<HeritageSite>>() {}.type
            val sitesFromJson: List<HeritageSite> = Gson().fromJson(reader, type)
            
            // Get current sites to preserve progress
            val existingSites = dao.getAllSites().first().associateBy { it.id }
            
            val sitesToInsert = sitesFromJson.map { jsonSite ->
                val existing = existingSites[jsonSite.id]
                if (existing != null) {
                    // Update content but keep progress
                    jsonSite.copy(
                        isVisited = existing.isVisited,
                        isFactUnlocked = existing.isFactUnlocked
                    )
                } else {
                    jsonSite
                }
            }
            
            // Using insertSites which uses OnConflictStrategy.REPLACE
            dao.insertSites(sitesToInsert)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun calculateDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val r = 6371 // Earth radius in km
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2).pow(2) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLon / 2).pow(2)
        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        return r * c
    }

    override fun getSitesWithinRadius(
        allSites: List<HeritageSite>,
        userLat: Double,
        userLon: Double,
        radiusKm: Double
    ): List<Pair<HeritageSite, Double>> {
        return allSites.map { site ->
            site to calculateDistance(userLat, userLon, site.latitude, site.longitude)
        }.filter { it.second <= radiusKm }
            .sortedBy { it.second }
    }
}
