package com.example.modul5intent

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class CircleAreaActivity : AppCompatActivity() {

    private lateinit var inputRadius: EditText
    private lateinit var btnCalculate: Button
    private lateinit var textResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_circle_area)

        inputRadius = findViewById(R.id.inputRadius)
        btnCalculate = findViewById(R.id.btnCalculate)
        textResult = findViewById(R.id.textResult)

        btnCalculate.setOnClickListener {

            val radiusStr = inputRadius.text.toString()

            if (radiusStr.isNotEmpty()) {

                val r = radiusStr.replace(",", ".").toDouble()
                val luas = Math.PI * r * r

                textResult.text = "Luas: %.2f".format(luas)

            } else {
                inputRadius.error = "Masukkan nilai jari-jari"
            }
        }
    }
}
