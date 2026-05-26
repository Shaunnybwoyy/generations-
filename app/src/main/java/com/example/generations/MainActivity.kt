package com.example.generations

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val edtYear = findViewById<EditText>(R.id.edtYear)
        val btnCheck = findViewById<Button>(R.id.btnCheck)
        val txtResult = findViewById<TextView>(R.id.txtResult)

        btnCheck.setOnClickListener {
            val yearText = edtYear.text.toString()
            if (yearText.isNotEmpty()) {
                val year = try {
                    yearText.toInt()
                } catch (e: NumberFormatException) {
                    0
                }

                val result = when (year) {
                    in 1928..1945 -> getString(R.string.silent_generation)
                    in 1946..1964 -> getString(R.string.baby_boomers)
                    in 1965..1980 -> getString(R.string.generation_x)
                    in 1981..1996 -> getString(R.string.millennials)
                    in 1997..2012 -> getString(R.string.generation_z)
                    in 2013..2025 -> getString(R.string.generation_alpha)
                    else -> getString(R.string.year_out_of_range)
                }

                txtResult.text = result
            }
        }
    }
}
