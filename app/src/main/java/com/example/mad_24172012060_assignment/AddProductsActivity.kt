package com.example.mad_24172012060_assignment

import android.app.DatePickerDialog
import android.content.Intent
import android.icu.util.Calendar
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddProductsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_products)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val photoBox = findViewById<ConstraintLayout>(R.id.photoBox)
        photoBox.setOnClickListener {
            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            startActivity(intent)
        }

        // 📅 When user taps → open calendar
        val expiryDateEditText = findViewById<EditText>(R.id.etExpiryDate)
        expiryDateEditText.apply {
            isFocusable = false  // So the keyboard doesn’t open
            isClickable = true
            setOnClickListener {
                val c = Calendar.getInstance()
                val year = c.get(Calendar.YEAR)
                val month = c.get(Calendar.MONTH)
                val day = c.get(Calendar.DAY_OF_MONTH)

                val datePicker = DatePickerDialog(
                    this@AddProductsActivity,
                    { _, selectedYear, selectedMonth, selectedDay ->
                        // You can show selected date in the EditText if you want
                        setText("$selectedDay/${selectedMonth + 1}/$selectedYear")
                    },
                    year,
                    month,
                    day
                )
                datePicker.show()
            }
        }
        // ➕ Button to go to dashboard
        val addProductBtn = findViewById<Button>(R.id.btnAdd)
        addProductBtn.setOnClickListener {
            val intent = Intent(this, InventoryActivity::class.java)
            startActivity(intent)
        }
    }
}