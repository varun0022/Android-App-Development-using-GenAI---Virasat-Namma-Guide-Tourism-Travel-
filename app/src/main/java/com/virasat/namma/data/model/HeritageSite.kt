package com.virasat.namma.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "heritage_sites")
data class HeritageSite(
    @PrimaryKey val id: String,
    val nameEn: String,
    val nameKn: String,
    val locationName: String = "",
    val descriptionEn: String,
    val descriptionKn: String,
    val historicalSignificanceEn: String = "",
    val historicalSignificanceKn: String = "",
    val architecturalSignificanceEn: String = "",
    val architecturalSignificanceKn: String = "",
    val imageUrl: String,
    val audioUrl: String,
    val qrHiddenFactEn: String = "",
    val qrHiddenFactKn: String = "",
    val latitude: Double,
    val longitude: Double,
    var isVisited: Boolean = false,
    var isFactUnlocked: Boolean = false
) : Parcelable
