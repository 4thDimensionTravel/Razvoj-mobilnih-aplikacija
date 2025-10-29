package com.raf.ispit.rmaKol.database.repository


import com.raf.ispit.rmaKol.database.AppDatabase
import com.raf.ispit.rmaKol.database.entities.CatDetails
import com.raf.ispit.rmaKol.database.entities.CatImage
import com.raf.ispit.rmaKol.networking.model.CatsApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okio.IOException
import javax.inject.Inject

class CatsRepository @Inject constructor(
    private val catApi: CatsApi,
    private val database: AppDatabase
) {

    //suspend pauzira/pusta bez blokiranja treda
    suspend fun fetchAllCats(): List<CatDetails> {
        return try {
            val netCats = withContext(Dispatchers.IO) {
                catApi.getAllCats()
            }
            getImages(netCats)
            withContext(Dispatchers.IO) {
                database.catDao().insertAllCats(netCats)
            }
            netCats
        } catch (error: IOException) {
            error.printStackTrace()
            return withContext(Dispatchers.IO) {
                database.catDao().getAllCats()
            }
        }
    }



    private fun getImages(cats: List<CatDetails>) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                cats.forEach { cat ->
                    val catImages = catApi.getPhotosForABreed(breedID = cat.id)
                    catImages.forEach { it.catid = cat.id }
                    database.catDao().insertImagesForABreed(catImages)
                }
            } catch (error: IOException) {
                error.printStackTrace()
            }
        }
    }
}