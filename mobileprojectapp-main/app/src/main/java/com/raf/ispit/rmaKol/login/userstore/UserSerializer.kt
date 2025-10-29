package com.raf.ispit.rmaKol.login.userstore

import androidx.datastore.core.Serializer
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.InputStream
import java.io.OutputStream
import java.nio.charset.StandardCharsets

class UserSerializer : Serializer<UserData>{
    override val defaultValue: UserData = UserData.EMPTY

    override suspend fun readFrom(input: InputStream): UserData {

        val text = String(input.readBytes(),charset = StandardCharsets.UTF_8)
        return try{
            Json.decodeFromString<UserData>(text)
        }catch (error : Exception){
            throw error
        }
    }

    override suspend fun writeTo(t: UserData, output: OutputStream) {
        withContext(Dispatchers.IO){
            output.write(Json.encodeToString(t).toByteArray())
        }

    }

}