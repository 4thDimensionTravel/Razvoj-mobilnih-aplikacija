package com.raf.ispit.rmaKol.networking.modules

import com.raf.ispit.rmaKol.networking.model.LeaderBoardApi
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.create
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LeaderboardApiModule {


    @Provides
    @Singleton
    fun provideLeaderboardApi(@Named("leaderboardretrofit") retrofit: Retrofit) : LeaderBoardApi = retrofit.create()
}