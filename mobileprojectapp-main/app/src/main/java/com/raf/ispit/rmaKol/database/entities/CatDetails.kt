package com.raf.ispit.rmaKol.database.entities

import android.annotation.SuppressLint
import androidx.room.ColumnInfo
import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.Junction
import androidx.room.PrimaryKey
import androidx.room.Relation
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Transient

@SuppressLint("UnsafeOptInUsageError")
@Serializable
@Entity(tableName = "cats")
data class CatDetails(
    @PrimaryKey
    @ColumnInfo(name = "catsid")
    val id: String,
    val name: String,
    val description: String,
    @SerialName("origin")
    val country: String,
    @SerialName("temperament")
    val attributes: String,
    @SerialName("life_span")
    val lifespan: String,
    @SerialName("alt_names")
    val alias: String = "",
    @Embedded(prefix = "weight_")
    val weight: CatWeight = CatWeight(),
    @Embedded
    var image: CatImage = CatImage.emptyImage,
    @SerialName("adaptability")
    val adaptability: Int,
    @SerialName("child_friendly")
    val childFriendly: Int,
    @SerialName("dog_friendly")
    val dogFfriendly: Int,
    @SerialName("energy_level")
    val energyLevel: Int,
    @SerialName("grooming")
    val grooming: Int,
    @SerialName("rare")
    val rare: Int,
    @SerialName("wikipedia_url")
    val wikipedia: String = "",
){
    companion object {
        val emptyDetails = CatDetails(id = "", name = "",country = "", lifespan = "", alias = "",
            description = "", adaptability = 0, childFriendly = 0, dogFfriendly = 0, energyLevel = 0, grooming = 0, rare = 0, wikipedia = "", attributes = "")
    }
}

//
//@Serializable
//data class Atributes(
//    @SerialName("adaptability")
//    val adaptability: Int = 0,
//    @SerialName("child_friendly")
//    val childFriendly: Int = 0,
//    @SerialName("dog_friendly")
//    val dogFfriendly: Int = 0,
//    @SerialName("energy_level")
//    val energyLevel: Int = 0,
//    @SerialName("grooming")
//    val grooming: Int = 0,
//)
//

@Entity(primaryKeys = ["catsid","imageid"], tableName = "catcrossref")
data class CatImageCrossRef(
    val catsid: String,
    val imageid: String,
)

data class CatImages(
    @Embedded val cat: CatDetails,
    @Relation(
        parentColumn = "catsid",
        entityColumn = "imageid",
        associateBy = Junction(CatImageCrossRef::class)
    )
    val images: List<CatImage>
)

@Serializable
@Entity(tableName = "catimages")
data class CatImage(
    @PrimaryKey
    @ColumnInfo(name = "imageid")
    val id: String,
    @Transient
    var catid: String = "",
    val width: Int = 0,
    val height: Int = 0,
    val url: String = "",
){
    companion object {
        val emptyImage = CatImage("","",0,0,"")
    }
}


@Serializable
data class CatWeight(
    val imperial: String = "",
    val metric: String = "",
)
