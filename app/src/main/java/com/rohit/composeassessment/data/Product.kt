package com.rohit.composeassessment.data

import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val rating: String,
    val description: String,
    @SerializedName("imageUrl")
    val image: String
)
