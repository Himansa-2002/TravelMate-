package com.example.lab02

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.LinearLayout


class Home02 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_home02)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ✅ Navigate to Tour page when clicking
        val eventCard = findViewById<LinearLayout>(R.id.eventCard01)
        eventCard.setOnClickListener {
            val intent = Intent(this, Tour::class.java)
            startActivity(intent)
        }


        // ✅ Navigate to Checklist page when clicking "Check List"
        val btnCheckList = findViewById<LinearLayout>(R.id.btnCheckList)
        btnCheckList.setOnClickListener {
            val intent = Intent(this, Checklist::class.java)
            startActivity(intent)
        }

        // 🔹 Add Tour button click navigation
        val addTourBtn = findViewById<Button>(R.id.button3)
        addTourBtn.setOnClickListener {
            val intent = Intent(this, AddTour02::class.java)
            startActivity(intent)
        }
    }
}
