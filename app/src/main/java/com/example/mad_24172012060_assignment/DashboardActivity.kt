package com.example.mad_24172012060_assignment

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DashboardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val ProfileBtn = findViewById<ImageView>(R.id.btnProfile)
        ProfileBtn.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
        val InventoryBtn = findViewById<ImageView>(R.id.btnInventory)
        InventoryBtn.setOnClickListener {
            val intent = Intent(this, InventoryActivity::class.java)
            startActivity(intent)
        }
        val AddProductBtn = findViewById<Button>(R.id.btnAddProduct)
        AddProductBtn.setOnClickListener {
            val intent = Intent(this, AddProductsActivity::class.java)
            startActivity(intent)
        }
        val NotificationBtn = findViewById<ImageView>(R.id.imgNotification)
        NotificationBtn.setOnClickListener {
            val intent = Intent(this, NotificationsActivity::class.java)
            intent.putExtra("from", "dashboard")
            startActivity(intent)
        }
    }
}