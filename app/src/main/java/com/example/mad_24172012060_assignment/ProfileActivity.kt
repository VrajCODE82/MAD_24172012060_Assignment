package com.example.mad_24172012060_assignment

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_profile)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val LogoutBtn = findViewById<TextView>(R.id.tvLogout)
        LogoutBtn.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
        }

        val InventoryBtn = findViewById<ImageView>(R.id.btnInventory)
        InventoryBtn.setOnClickListener {
            val intent = Intent(this, InventoryActivity::class.java)
            startActivity(intent)
        }
        val HomeBtn = findViewById<ImageView>(R.id.btnHome)
        HomeBtn.setOnClickListener {
            val intent = Intent(this, DashboardActivity::class.java)
            startActivity(intent)
        }
        val NotificationBtn = findViewById<ImageView>(R.id.imgNotification)
        NotificationBtn.setOnClickListener {
            val intent = Intent(this, NotificationsActivity::class.java)
            intent.putExtra("from", "profile")
            startActivity(intent)
        }
    }
}