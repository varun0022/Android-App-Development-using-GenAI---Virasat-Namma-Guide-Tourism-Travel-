package com.virasat.namma.data.local

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.RoomDatabase
import androidx.room.Update
import com.virasat.namma.data.model.HeritageSite
import kotlinx.coroutines.flow.Flow

@Dao
interface HeritageDao {
    @Query("SELECT * FROM heritage_sites")
    fun getAllSites(): Flow<List<HeritageSite>>

    @Query("SELECT * FROM heritage_sites WHERE id = :id")
    suspend fun getSiteById(id: String): HeritageSite?

    @Query("SELECT * FROM heritage_sites WHERE id = :id")
    fun getSiteByIdFlow(id: String): Flow<HeritageSite?>

    @Query("SELECT * FROM heritage_sites WHERE isVisited = 1")
    fun getVisitedSites(): Flow<List<HeritageSite>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSites(sites: List<HeritageSite>)

    @Update
    suspend fun updateSite(site: HeritageSite)

    @Query("UPDATE heritage_sites SET isVisited = 1 WHERE id = :id")
    suspend fun markAsVisited(id: String)

    @Query("UPDATE heritage_sites SET isFactUnlocked = 1 WHERE id = :id")
    suspend fun unlockFact(id: String)
}

@Database(entities = [HeritageSite::class, VisitRecord::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun heritageDao(): HeritageDao
    abstract fun visitDao(): VisitDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: android.content.Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = androidx.room.Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "virasat_namma_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
