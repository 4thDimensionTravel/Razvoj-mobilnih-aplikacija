package com.raf.ispit.rmaKol.database.module

import com.raf.ispit.rmaKol.database.AppDatabase
import com.raf.ispit.rmaKol.database.builder.AppDBuilder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DataBaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(builder: AppDBuilder) : AppDatabase {
        return builder.build()
    }

}