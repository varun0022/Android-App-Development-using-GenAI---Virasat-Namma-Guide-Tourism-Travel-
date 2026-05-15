package com.virasat.namma.di

import android.content.Context
import com.virasat.namma.data.local.AppDatabase
import com.virasat.namma.data.local.HeritageDao
import com.virasat.namma.data.local.VisitDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }

    @Provides
    fun provideHeritageDao(database: AppDatabase): HeritageDao {
        return database.heritageDao()
    }

    @Provides
    fun provideVisitDao(database: AppDatabase): VisitDao {
        return database.visitDao()
    }
}
