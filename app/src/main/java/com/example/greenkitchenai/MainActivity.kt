package com.example.greenkitchenai

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.viewpager2.widget.ViewPager2
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        val cardConverter = findViewById<com.google.android.material.card.MaterialCardView>(R.id.QuickUnitConverter)
        cardConverter.setOnClickListener {
            val intent = Intent(this, QuickUnitConverter::class.java)
            startActivity(intent)
        }


        val cardSubstitute = findViewById<com.google.android.material.card.MaterialCardView>(R.id.SubstituteCard)
        cardSubstitute.setOnClickListener {
            val intent = Intent(this, SubstituteActivity::class.java)
            startActivity(intent)
        }


        setupNutritionChart()
        setupImageSlider()
    }

    private fun setupNutritionChart() {
        val pieChart = findViewById<PieChart>(R.id.nutritionChart)
        pieChart.apply {
            setBackgroundColor(Color.TRANSPARENT)
            setHoleColor(Color.TRANSPARENT)
            description.isEnabled = false
            centerText = "Daily\nNutrition"
            setCenterTextColor(Color.parseColor("#2E7D32"))
            animateY(1400)
        }

        val entries = ArrayList<PieEntry>().apply {
            add(PieEntry(30f, "Protein"))
            add(PieEntry(20f, "Fiber"))
            add(PieEntry(50f, "Carbs"))
        }

        val dataSet = PieDataSet(entries, "").apply {
            colors = listOf(
                Color.parseColor("#FFA726"),
                Color.parseColor("#66BB6A"),
                Color.parseColor("#42A5F5")
            )
            valueTextColor = Color.WHITE
            valueTextSize = 14f
        }

        pieChart.data = PieData(dataSet)
        pieChart.invalidate()
    }

    private fun setupImageSlider() {
        val images = listOf(
            R.drawable.img1, R.drawable.img2, R.drawable.img3, R.drawable.img4, R.drawable.img5
        )
        val viewPager = findViewById<ViewPager2>(R.id.viewPager)
        viewPager.adapter = ImageAdapter(images)

        val handler = Handler(Looper.getMainLooper())
        val runnable = object : Runnable {
            override fun run() {
                val totalItems = viewPager.adapter?.itemCount ?: 0
                if (totalItems > 0) {
                    viewPager.currentItem = (viewPager.currentItem + 1) % totalItems
                }
                handler.postDelayed(this, 3000)
            }
        }
        handler.postDelayed(runnable, 3000)
    }
}