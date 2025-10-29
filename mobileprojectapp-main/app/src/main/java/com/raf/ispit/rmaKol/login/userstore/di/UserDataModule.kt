package com.raf.ispit.rmaKol.login.userstore.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.core.DataStoreFactory
import androidx.datastore.dataStoreFile
import com.raf.ispit.rmaKol.login.userstore.UserData
import com.raf.ispit.rmaKol.login.userstore.UserSerializer
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserDataModule {

    @Provides
    @Singleton
    fun provideUserDataStore(
        @ApplicationContext context: Context,
    ) : DataStore<UserData>{
        return DataStoreFactory.create(
            produceFile = { context.dataStoreFile("userdata.json") },
            serializer = UserSerializer()
        )
    }

}