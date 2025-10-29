package com.raf.ispit.rmaKol.database.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Upsert
import com.raf.ispit.rmaKol.database.entities.CatDetails
import com.raf.ispit.rmaKol.database.entities.CatImage
import com.raf.ispit.rmaKol.database.entities.CatImages

//Data Access Object
@Dao
interface CatDao {

    @Query("SELECT * FROM cats")
    fun getAllCats(): List<CatDetails>

    @Query("SELECT * FROM cats WHERE catsid NOT LIKE '%' || :current || '%' AND catsid NOT LIKE '%' || :correctName || '%' ORDER BY RANDOM()")
    fun getOtherCat(current: String, correctName: String) : CatDetails
    @Query("SELECT * FROM cats WHERE catsid NOT LIKE '%' || :correctName || '%' AND catsid NOT LIKE '%' || :falseName || '%' ORDER BY RANDOM() LIMIT 1")
    fun getAnyThatIsNotPresent(correctName: String, falseName: String) : CatDetails

    @Query("SELECT * FROM cats WHERE NOT (attributes LIKE '%' || :temps || '%') ORDER BY RANDOM() LIMIT 3")
    fun getAllWithoutCorrectTemperament(temps: String) : List<CatDetails>

    @Upsert //Kombinacija Update i Insert ako vec postoji Update ako ne postoji Insert
    fun insertAllCats(cats: List<CatDetails>)

    @Query("SELECT * FROM cats WHERE attributes LIKE '%' || :temp || '%' ORDER BY RANDOM()")
    fun getWithTemperaments(temp: String) : CatDetails

    @Query("SELECT catsid FROM cats")
    fun getRaces() : List<String>

    @Upsert
    fun insertImagesForABreed(images: List<CatImage>)

    @Transaction//Ako neki deo ne prodje cela upit puca
    @Query("SELECT * FROM cats WHERE catid = :name")
    fun getImageForCat(name: String) : List<CatImages>

    @Query("SELECT * FROM catimages WHERE catid=:catid")
    fun getImagesForACat(catid: String): List<CatImage>

    @Query("SELECT * FROM cats WHERE catsid NOT LIKE '%' || :currentCat || '%' AND attributes LIKE '%' || :temp || '%' ")
    fun getWithTemperamentsThatIsNotThisCat(temp: String, currentCat: String) : CatDetails

    @Query("SELECT * FROM cats WHERE catsid NOT LIKE '%' || :catid || '%' ORDER BY RANDOM() LIMIT 3 ")
    fun getAllExceptCorrect(catid: String) : List<CatDetails>

    @Query("SELECT * FROM cats WHERE catsid = :name")
    fun getSpecificCat(name: String): CatDetails

    @Query("SELECT DISTINCT attributes FROM cats")
    fun getTemperaments() : List<String>


}