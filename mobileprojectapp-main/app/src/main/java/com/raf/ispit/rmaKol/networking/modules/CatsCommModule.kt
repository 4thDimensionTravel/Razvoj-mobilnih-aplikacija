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
import java.util.concurrent.TimeUnit
import javax.inject.Named
import javax.inject.Singleton


//FABRIKA ZA MODULE/API
@Module
@InstallIn(SingletonComponent::class)
object CatsCommModule {

    @Singleton
    @Provides
    @Named("catsclient")
    fun provideCatHttpClient() : OkHttpClient{
        return OkHttpClient.Builder()
            // koja služi za slanje i primanje mrežnih zahteva
            .addInterceptor{
                val updateRequest = it.request().newBuilder()
                    .addHeader("x-api-key", "live_ba7C2d0x9M4l6qJHWOGqKBrJENt6yyiAmDl5eewIwaGuLdSR0A1A3VYX6GiezVMP")
                    .build()
                it.proceed(updateRequest)
            }
            //drugi loguje response
            .addInterceptor(
                HttpLoggingInterceptor().apply {
                    setLevel(HttpLoggingInterceptor.Level.BODY)
                }
            )
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    @Provides
    @Singleton
    @Named("catretrofit")
    fun provideCatRetrofit(
        @Named("catsclient") catHttpClient: OkHttpClient,
    ): Retrofit {
        //Retrofit je biblioteka koja sluzi za konverotvanje odgovora u JSON
        return Retrofit.Builder() //Da bi instancirali svoj HTTP API interfejs,
            // potrebno je da prvo napravite Retrofit objekat,
            // i uz pomoc Retrofit objekta instancirate svoj api interfejs.
            .baseUrl("https://api.thecatapi.com/v1/")
            .client(catHttpClient)
            .addConverterFactory(AppJson.asConverterFactory("application/json".toMediaType()))
            //Retrofit: Konvertori
            //Ima podrsku za dosta konvertora koji serijalizuju i deserijalizuju nase podatke
            //Mi koristimo KotlinX konvertor za JSON format

            .build()
    }
}

//.build() na kraju funkcije provideCatRetrofit() vraća potpuno konfigurisan Retrofit objekat koji:
//Zna na koji API da šalje zahteve (baseUrl).
//Koristi vaš OkHttpClient (sa headerima i timeout-ima).
//Može da parsira JSON odgovore u Kotlin objekte.