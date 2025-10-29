package com.raf.ispit.rmaKol.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.raf.ispit.rmaKol.database.dao.CatDao
import com.raf.ispit.rmaKol.database.dao.OnlyMyLeaderboardDao
import com.raf.ispit.rmaKol.database.entities.CatDetails
import com.raf.ispit.rmaKol.database.entities.CatImage
import com.raf.ispit.rmaKol.database.entities.CatImageCrossRef
import com.raf.ispit.rmaKol.database.entities.LeaderboardOnlyMyDetails


@Database(
    version = 3,
    entities = [CatDetails::class, CatImage::class, CatImageCrossRef::class,LeaderboardOnlyMyDetails::class],
    exportSchema = true,
)
//Room je biblioteka koja se koristi za rad sa SQL LITE BAZOM PODATAKA
abstract class AppDatabase : RoomDatabase(){
    abstract fun catDao() : CatDao

    abstract fun onlyMyLeaderboardDao() : OnlyMyLeaderboardDao
}