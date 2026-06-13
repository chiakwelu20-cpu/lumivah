package com.example.data.model

data class Designer(
    val id: String,
    val name: String,
    val brandName: String,
    val country: String,
    val city: String,
    val bio: String,
    val specialties: List<String>,
    val imageUrl: String = ""
)

data class Product(
    val id: String,
    val name: String,
    val designerId: String,
    val designerName: String,
    val priceUSD: Double,
    val description: String,
    val category: String,
    val fabrics: List<String>,
    val sizes: List<String>,
    val rating: Double,
    val isReadyToWear: Boolean = true,
    val imageUrl: String = ""
)
