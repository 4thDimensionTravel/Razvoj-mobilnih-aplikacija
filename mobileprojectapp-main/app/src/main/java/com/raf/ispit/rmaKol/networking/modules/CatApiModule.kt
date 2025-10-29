package com.raf.ispit.rmaKol.networking.modules

import com.raf.ispit.rmaKol.networking.model.CatsApi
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
object CatApiModule {

    //Instanciramo CatsApi
    @Singleton
    @Provides
    fun provideCatApi(@Named("catretrofit") retrofit: Retrofit): CatsApi = retrofit.create()

}