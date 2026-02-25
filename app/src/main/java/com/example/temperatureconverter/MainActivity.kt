package com.example.temperatureconverter


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tempInput = findViewById<EditText>(R.id.etTemperature)
        val cToFBtn = findViewById<Button>(R.id.btnCtoF)
        val fToCBtn = findViewById<Button>(R.id.btnFtoC)
        val resultText = findViewById<TextView>(R.id.tvResult)

        cToFBtn.setOnClickListener {
            val value = tempInput.text.toString()
            if (value.isEmpty()) {
                Toast.makeText(this, "Enter temperature", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val celsius = value.toDouble()
            val fahrenheit = (celsius * 9 / 5) + 32
            resultText.text = "Fahrenheit = %.2f °F".format(fahrenheit)
        }

        fToCBtn.setOnClickListener {
            val value = tempInput.text.toString()
            if (value.isEmpty()) {
                Toast.makeText(this, "Enter temperature", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fahrenheit = value.toDouble()
            val celsius = (fahrenheit - 32) * 5 / 9
            resultText.text = "Celsius = %.2f °C".format(celsius)
        }
    }
}