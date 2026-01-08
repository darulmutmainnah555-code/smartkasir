package com.example.smartkasir.ui.product

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.smartkasir.R

class ProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val rv = findViewById<RecyclerView>(R.id.rvProduct)

        val products = listOf(
            Product("Beras", 12000, 20),
            Product("Gula", 14000, 15),
            Product("Minyak", 18000, 10),
            Product("Telur", 25000, 8)
        )

        rv.layoutManager = LinearLayoutManager(this)
        rv.adapter = ProductAdapter(products)
    }
}

data class Product(
    val name: String,
    val price: Int,
    val stock: Int
)
