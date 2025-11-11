package com.example.shoppingcart

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {
    private lateinit var btnBack: ImageView
    private lateinit var btnMinus: ImageView
    private lateinit var btnPlus: ImageView
    private lateinit var btnDelete: ImageView
    private lateinit var tvQuantity: TextView
    private lateinit var tvProductPrice: TextView
    private lateinit var tvTotal: TextView
    private lateinit var btnPlaceOrder: Button

    private var quantity: Int = 1
    private var productPrice: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        btnBack = findViewById(R.id.btnBack)
        btnMinus = findViewById(R.id.btnMinus)
        btnPlus = findViewById(R.id.btnPlus)
        btnDelete = findViewById(R.id.btnDelete)
        tvQuantity = findViewById(R.id.tvQuantity)
        tvProductPrice = findViewById(R.id.tvProductPrice)
        tvTotal = findViewById(R.id.tvTotal)
        btnPlaceOrder = findViewById(R.id.btnPlaceOrder)
        productPrice = intent.getIntExtra("PRODUCT_PRICE", 120)

        tvProductPrice.text = "${productPrice}$"
        quantity = 2
        updateTotal()

        btnBack.setOnClickListener {
            finish()
        }

        btnPlus.setOnClickListener {
            quantity++
            updateQuantityAndTotal()
        }

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateQuantityAndTotal()
            } else {
                Toast.makeText(this, "Quantity cannot be less than 1", Toast.LENGTH_SHORT).show()
            }
        }

        btnDelete.setOnClickListener {
            Toast.makeText(this, "Item removed from cart", Toast.LENGTH_SHORT).show()
            finish()
        }

        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessfullyPopActivity::class.java)
            startActivity(intent)
        }
    }

    private fun updateQuantityAndTotal() {
        tvQuantity.text = quantity.toString()
        updateTotal()
    }

    private fun updateTotal() {
        val total = productPrice * quantity
        tvTotal.text = "$total $"
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}