package com.example.shoppingcart

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProductActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product)

        val productImage = findViewById<ImageView>(R.id.productImage)
        val newPrice = findViewById<TextView>(R.id.newPrice)
        val btnAddToCart = findViewById<Button>(R.id.btnAddToCart)
        productImage.setImageResource(R.drawable.pic_1)
        val priceText = newPrice.text.toString().replace("$", "").trim()
        val price = priceText.toIntOrNull() ?: 120

        btnAddToCart.setOnClickListener {
            val intent = Intent(this, MyCartActivity::class.java)
            intent.putExtra("PRODUCT_PRICE", price)
            startActivity(intent)
        }
    }
}
