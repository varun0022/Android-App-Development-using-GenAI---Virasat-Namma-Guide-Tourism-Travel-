package com.virasat.namma.data.local

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class VisitDaoTest {

    private lateinit var db: AppDatabase
    private lateinit var dao: VisitDao

    @Before
    fun createDb() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, AppDatabase::class.java).build()
        dao = db.visitDao()
    }

    @After
    fun closeDb() {
        db.close()
    }

    @Test
    fun writeAndReadVisits() = runBlocking {
        val record = VisitRecord("SITE_1", "Temple", System.currentTimeMillis(), true)
        dao.insertVisit(record)
        
        val allVisits = dao.getAllVisits().first()
        assertEquals(allVisits[0].siteId, "SITE_1")
        assertEquals(allVisits[0].isUnlocked, true)
    }
}
