package com.example.myapplication

import android.os.Bundle
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.gridview)

        val gridView = findViewById<GridView>(R.id.main)
        gridView.adapter = ImageAdapter(this)
    }
}
