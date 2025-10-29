package com.raf.ispit.rmaKol.networking.modules

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.raf.ispit.rmaKol.networking.serialization.AppJson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.net.SocketTimeoutException
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LeaderboardCommModule {

    @Singleton
    @Provides
    @Named("leaderboardclient")
    //Koristimo OkHttpClient kada pravimo zahtev i posle obradjujemo dogovor
    fun provideLeaderboardHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .addInterceptor {
                val updatedRequest = it.request().newBuilder()
                    .addHeader("Custom-Header", "")
                    .build()
                try {
                    it.proceed(updatedRequest)
                } catch (e: SocketTimeoutException) {
                    throw e
                }
            }
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    level = HttpLoggingInterceptor.Level.BODY
                }
            )
            .connectTimeout(20, TimeUnit.SECONDS)
            .readTimeout(20, TimeUnit.SECONDS)
            .writeTimeout(20, TimeUnit.SECONDS)
            .build()
    }

    @Singleton
    @Provides
    @Named("leaderboardretrofit")
    fun provideLeaderboardRetrofit(
        @Named("leaderboardclient") leaderboardHttpClient: OkHttpClient
    ): Retrofit {
        return Retrofit.Builder()
            .baseUrl("https://rma.finlab.rs/")
            .client(leaderboardHttpClient)
            .addConverterFactory(AppJson.asConverterFactory("application/json".toMediaType()))
            .build()
    }
}
