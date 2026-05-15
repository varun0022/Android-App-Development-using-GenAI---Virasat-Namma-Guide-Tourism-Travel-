package com.virasat.namma.di

import com.virasat.namma.data.repository.HeritageRepository
import com.virasat.namma.data.repository.HeritageRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindHeritageRepository(
        heritageRepositoryImpl: HeritageRepositoryImpl
    ): HeritageRepository
}
