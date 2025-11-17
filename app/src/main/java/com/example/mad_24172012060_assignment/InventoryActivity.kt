package com.example.mad_24172012060_assignment

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class InventoryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_inventory)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val ProfileBtn = findViewById<ImageView>(R.id.navProfile)
        ProfileBtn.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            startActivity(intent)
        }
        val HomeBtn = findViewById<ImageView>(R.id.navHome)
        HomeBtn.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
        }
        val AddProductBtn = findViewById<Button>(R.id.btnAdd)
        AddProductBtn.setOnClickListener {
            val intent = Intent(this, AddProductsActivity::class.java)
            startActivity(intent)
        }
        val NotificationBtn = findViewById<ImageView>(R.id.imgNotification)
        NotificationBtn.setOnClickListener {
            val intent = Intent(this, NotificationsActivity::class.java)
            intent.putExtra("from", "inventory")
            startActivity(intent)
        }
    }
}