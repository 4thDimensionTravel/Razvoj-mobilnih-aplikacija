package com.raf.ispit.rmaKol.login.userstore

import androidx.datastore.core.DataStore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.runBlocking
import javax.inject.Inject

class ProfileDataStore @Inject constructor(
    private val dataStore: DataStore<UserData>
) {

    private val scope = CoroutineScope(Dispatchers.IO)

    val profileData = dataStore.data.stateIn(
        scope = scope,
        started = SharingStarted.Eagerly,
        initialValue = runBlocking { dataStore.data.first() }
    )

    suspend fun updateProfileData(
        data: UserData
    ){
        dataStore.updateData {
            data
        }
    }
}