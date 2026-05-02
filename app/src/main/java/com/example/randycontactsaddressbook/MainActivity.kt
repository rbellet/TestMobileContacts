/*
Name: Randy Bellet
Date: 2026-04-23
Application: Randy Bellet - Contacts Address Book
*/
package com.example.randycontactsaddressbook

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnAvaDetails: Button = findViewById(R.id.btnAvaDetails)
        val btnAmeliaDetails: Button = findViewById(R.id.btnAmeliaDetails)

        btnAvaDetails.setOnClickListener {
            startActivity(Intent(this, AvaDetailActivity::class.java))
        }

        btnAmeliaDetails.setOnClickListener {
            startActivity(Intent(this, AmeliaDetailActivity::class.java))
        }
    }
}
