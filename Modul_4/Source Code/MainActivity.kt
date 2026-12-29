package com.example.modul4activity

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import android.widget.PopupMenu
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val TAG = "MainActivity"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d(TAG, "onCreate called")

        // Menghubungkan tombol BUKA MENU
        val btnMenu = findViewById<Button>(R.id.btnMenu)

        btnMenu.setOnClickListener {
            val popupMenu = PopupMenu(this, btnMenu)

            popupMenu.menuInflater.inflate(
                R.menu.main_menu,
                popupMenu.menu
            )

            popupMenu.setOnMenuItemClickListener { item ->
                onOptionsItemSelected(item)
            }

            popupMenu.show()
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart called")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume called")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause called")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop called")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy called")
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.main_menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {

            R.id.menu_second_activity -> {
                val intent = Intent(this, SecondActivity::class.java)
                startActivity(intent)
                true
            }

            R.id.menu_show_toast -> {
                Toast.makeText(
                    this,
                    "Hello from MainActivity!",
                    Toast.LENGTH_SHORT
                ).show()
                true
            }

            R.id.menu_exit -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }
}
