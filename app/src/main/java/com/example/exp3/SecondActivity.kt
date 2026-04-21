package com.example.exp3

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {

    private lateinit var tvData: TextView
    private lateinit var btnBrowser: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        tvData = findViewById(R.id.tvData)
        btnBrowser = findViewById(R.id.btnBrowser)

        // 🔹 Receive Data
        val name = intent.getStringExtra("username")
        tvData.text = "Welcome $name"

        Toast.makeText(this, "Second Activity Loaded", Toast.LENGTH_SHORT).show()

        // 🔹 Implicit Intent - Browser
        btnBrowser.setOnClickListener {
            val browserIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com")
            )
            startActivity(browserIntent)
        }
    }
}