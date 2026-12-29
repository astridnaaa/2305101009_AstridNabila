package com.example.modul5intent

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Explicit Intent
        val btnOpenSecond = findViewById<Button>(R.id.btnOpenSecond)

        btnOpenSecond.setOnClickListener {
            val intent = Intent(this, SecondActivity::class.java)
            startActivity(intent)
        }

        // Implicit Intent
        val btnOpenBrowser = findViewById<Button>(R.id.btnOpenBrowser)

        btnOpenBrowser.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.unipma.ac.id")
            )
            startActivity(intent)
        }

        // Kalkulator Luas Lingkaran
        val btnCircleArea = findViewById<Button>(R.id.btnCircleArea)

        btnCircleArea.setOnClickListener {
            val intent = Intent(this, CircleAreaActivity::class.java)
            startActivity(intent)
        }
    }
}
