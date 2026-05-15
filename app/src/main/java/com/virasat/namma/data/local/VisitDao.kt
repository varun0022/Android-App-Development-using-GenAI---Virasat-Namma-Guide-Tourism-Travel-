package com.virasat.namma.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface VisitDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVisit(visit: VisitRecord)

    @Query("SELECT * FROM visit_records ORDER BY visitTimestamp DESC")
    fun getAllVisits(): Flow<List<VisitRecord>>

    @Query("SELECT EXISTS(SELECT 1 FROM visit_records WHERE siteId = :siteId)")
    suspend fun isVisited(siteId: String): Boolean
}
