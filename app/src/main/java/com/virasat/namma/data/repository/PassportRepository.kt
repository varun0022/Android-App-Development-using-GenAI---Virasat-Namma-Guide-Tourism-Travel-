package com.virasat.namma.data.repository

import com.virasat.namma.data.local.VisitDao
import com.virasat.namma.data.local.VisitRecord
import kotlinx.coroutines.flow.Flow

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PassportRepository @Inject constructor(private val visitDao: VisitDao) {

    val allVisits: Flow<List<VisitRecord>> = visitDao.getAllVisits()

    suspend fun saveVisit(siteId: String, siteName: String, isUnlocked: Boolean) {
        val record = VisitRecord(
            siteId = siteId,
            siteName = siteName,
            visitTimestamp = System.currentTimeMillis(),
            isUnlocked = isUnlocked
        )
        visitDao.insertVisit(record)
    }

    suspend fun isAlreadyVisited(siteId: String): Boolean {
        return visitDao.isVisited(siteId)
    }
}
