/*
Name: Randy Bellet
Date: 2026-04-23
Application: Randy Bellet - Contacts Address Book
*/
package com.example.randycontactsaddressbook

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AvaDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_ava_detail)

        val btnBackAva: Button = findViewById(R.id.btnBackAva)
        btnBackAva.setOnClickListener {
            finish()
        }
    }
}
