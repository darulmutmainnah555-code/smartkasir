package com.example.smartkasir.data

data class Product(
    val name: String,
    val price: Int
)

object ProductData {
    val products = listOf(
        Product("Beras", 12000),
        Product("Gula", 14000),
        Product("Minyak", 16000),
        Product("Telur", 20000)
    )
}
