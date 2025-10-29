package com.raf.ispit.rmaKol.database.builder

import android.content.Context
import androidx.room.Room
import com.raf.ispit.rmaKol.database.AppDatabase
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AppDBuilder @Inject constructor(
    @ApplicationContext private val context: Context
) {

    fun build() : AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            name = "cats.db"
        )
            .fallbackToDestructiveMigration()
            .build()
    }

}