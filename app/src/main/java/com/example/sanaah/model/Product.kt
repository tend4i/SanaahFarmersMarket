package com.example.sanaah.model

//Model
data class Product(
    var id: String? = null,            // Unique product ID
    val name: String? = null,          // Product name
    val category: String? = null,      // Category
    val brand: String? = null,         // Brand/manufacturer
    val price: String? = null,         // Product price (kept as String for Firebase consistency)
    val description: String? = null,   // Short description/details
    val stock: String? = null,         // Stock quantity
    val phoneNumber: String? = null,   // 📞 Seller's phone number
    val imageUrl: String? = null       // Cloudinary image URL
)