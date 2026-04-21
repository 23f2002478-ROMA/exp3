package com.example.exp3

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ThirdActivity : AppCompatActivity() {

    private lateinit var btnDial: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        btnDial = findViewById(R.id.btnDial)

        Toast.makeText(this, "Third Activity Loaded", Toast.LENGTH_SHORT).show()

        // 🔹 Implicit Intent - Dialer
        btnDial.setOnClickListener {
            val dialIntent = Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:1234567890")
            )
            startActivity(dialIntent)
        }
    }
}