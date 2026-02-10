package com.rohit.composeassessment.network

import com.rohit.composeassessment.data.Product
import retrofit2.http.GET

interface ApiService {
    @GET("866592d4df655060f42c")
    suspend fun getProducts(): List<Product>
}
