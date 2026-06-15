package com.example.lab02

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class HomePage : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home_page)

        // System bar insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 🔹 Add Tour button click navigation
        val addTourBtn = findViewById<Button>(R.id.buttonAddTour)
        addTourBtn.setOnClickListener {
            val intent = Intent(this, AddTour::class.java)
            startActivity(intent)
        }

        // 🔹 Check List button click navigation
        val checkListBtn = findViewById<LinearLayout>(R.id.btnCheckList)
        checkListBtn.setOnClickListener {
            val intent = Intent(this, Checklist::class.java)
            startActivity(intent)
        }

    }
}
