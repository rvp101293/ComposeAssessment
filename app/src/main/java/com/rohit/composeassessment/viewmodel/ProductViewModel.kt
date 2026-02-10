package com.rohit.composeassessment.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rohit.composeassessment.data.Product
import com.rohit.composeassessment.network.RetrofitClient
import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {
    var products by mutableStateOf<List<Product>>(emptyList())
    var cartCount by mutableStateOf(0)
    var isLoading by mutableStateOf(false)
    var showErrorPage by mutableStateOf(false)

    init {
        fetchProducts()
    }

    fun fetchProducts() {
        viewModelScope.launch {
            isLoading = true
            showErrorPage = false
            try {
                products = RetrofitClient.api.getProducts()
            } catch (e: Exception) {
                showErrorPage = true
            } finally {
                isLoading = false
            }
        }
    }
}
