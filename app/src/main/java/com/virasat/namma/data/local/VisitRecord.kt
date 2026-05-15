package com.virasat.namma.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "visit_records")
data class VisitRecord(
    @PrimaryKey val siteId: String,
    val siteName: String,
    val visitTimestamp: Long,
    val isUnlocked: Boolean
)
