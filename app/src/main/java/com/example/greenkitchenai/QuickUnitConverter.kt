package com.example.greenkitchenai

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class QuickUnitConverter : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quick_unit_converter)

        val inputValue = findViewById<EditText>(R.id.inputValue)
        val conversionSpinner = findViewById<Spinner>(R.id.conversionSpinner)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val resultDisplay = findViewById<TextView>(R.id.resultDisplay)


        val options = arrayOf(
            "Cup to Gram (Approx)",
            "Gram to Cup (Approx)",
            "Kilogram to Gram",
            "Gram to Kilogram",
            "Liter to Milliliter"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, options)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        conversionSpinner.adapter = adapter

        btnCalculate.setOnClickListener {
            val inputStr = inputValue.text.toString()

            if (inputStr.isNotEmpty()) {
                val value = inputStr.toDouble()
                val selected = conversionSpinner.selectedItem.toString()
                var result = 0.0
                var label = ""

                when (selected) {
                    "Cup to Gram (Approx)" -> {
                        result = value * 200
                        label = "g"
                    }
                    "Gram to Cup (Approx)" -> {
                        result = value / 200
                        label = "cups"
                    }
                    "Kilogram to Gram" -> {
                        result = value * 1000
                        label = "g"
                    }
                    "Gram to Kilogram" -> {
                        result = value / 1000
                        label = "kg"
                    }
                    "Liter to Milliliter" -> {
                        result = value * 1000
                        label = "ml"
                    }
                }


                resultDisplay.text = "Result: $result $label"
            } else {

                Toast.makeText(this, "Please enter a value first", Toast.LENGTH_SHORT).show()
            }
        }
    }
}