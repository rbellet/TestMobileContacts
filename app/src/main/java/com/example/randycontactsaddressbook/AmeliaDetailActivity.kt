/*
Name: Randy Bellet
Date: 2026-04-23
Application: Randy Bellet - Contacts Address Book
*/
package com.example.randycontactsaddressbook

import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AmeliaDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_amelia_detail)

        val btnBackAmelia: Button = findViewById(R.id.btnBackAmelia)
        btnBackAmelia.setOnClickListener {
            finish()
        }
    }
}
