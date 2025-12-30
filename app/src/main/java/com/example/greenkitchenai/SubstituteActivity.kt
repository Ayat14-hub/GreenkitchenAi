package com.example.greenkitchenai

import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.graphics.toColorInt 

data class IngredientSubstitute(
    val original: String,
    val replacement: String,
    val ratio: String,
    val note: String,
    val matchPercentage: Int
)

class SubstituteActivity : AppCompatActivity() {

    private val substituteData = listOf(

        IngredientSubstitute("Egg", "1/4 cup Applesauce", "1:1", "Great for binding in baking", 92),
        IngredientSubstitute("Baking Powder", "Baking Soda + Lemon", "1 tsp : 1/2 tsp", "Reacts fast", 75),
        IngredientSubstitute("Butter", "Mashed Avocado", "1:1", "Healthy but changes color", 65),
        IngredientSubstitute("Milk", "Almond Milk", "1:1", "Perfect for most recipes", 95),
        IngredientSubstitute("Honey", "Maple Syrup", "1:1", "Similar viscosity", 98),
        IngredientSubstitute("Lemon Zest", "Lemon Juice", "1/2 tsp : 2 tsp", "Lacks citrus oils", 60),
        IngredientSubstitute("Breadcrumbs", "Crushed Oats", "1:1", "Good for coating", 85)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_substitute)

        val searchView = findViewById<SearchView>(R.id.searchView)
        val resultLayout = findViewById<LinearLayout>(R.id.resultLayout)
        val txtInstructions = findViewById<TextView>(R.id.txtInstructions)

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                filterData(query, resultLayout, txtInstructions)
                return true
            }
            override fun onQueryTextChange(newText: String?): Boolean {
                filterData(newText, resultLayout, txtInstructions)
                return true
            }
        })
    }

    private fun filterData(query: String?, layout: LinearLayout, instructions: TextView) {
        layout.removeAllViews()
        if (query.isNullOrBlank()) {
            instructions.visibility = View.VISIBLE
            return
        }
        instructions.visibility = View.GONE

        val results = substituteData.filter { it.original.contains(query, ignoreCase = true) }

        if (results.isEmpty()) {
            val emptyTxt = TextView(this).apply {
                text = "No results found for '$query'"
                textAlignment = View.TEXT_ALIGNMENT_CENTER
            }
            layout.addView(emptyTxt)
        } else {
            for (item in results) {
                createSubstituteCard(item, layout)
            }
        }
    }

    private fun createSubstituteCard(item: IngredientSubstitute, layout: LinearLayout) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 40, 40, 40)
            setBackgroundResource(android.R.drawable.dialog_holo_light_frame)
            val params = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
            params.setMargins(0, 0, 0, 30)
            layoutParams = params
        }

        val title = TextView(this).apply {
            // استخدام String Templates بدلاً من Concatenation
            text = "${item.original} ➔ ${item.replacement}"
            textSize = 18f // في الكود نكتب الرقم كـ Float فقط، لا نكتب 18sp
            setTypeface(null, Typeface.BOLD)
            setTextColor("#1B5E20".toColorInt()) // استخدام الامتداد الصحيح للألوان
        }

        val matchLabel = TextView(this).apply {
            text = "Similarity Match: ${item.matchPercentage}%"
            textSize = 14f
            setPadding(0, 15, 0, 5)
        }

        val chart = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = 100
            progress = item.matchPercentage
            scaleY = 2.5f

            val colorHex = when {
                item.matchPercentage >= 85 -> "#4CAF50"
                item.matchPercentage >= 65 -> "#FF9800"
                else -> "#F44336"
            }
            progressDrawable.setTint(colorHex.toColorInt())
        }

        val details = TextView(this).apply {
            text = "Ratio: ${item.ratio}\nNote: ${item.note}"
            textSize = 14f
            setPadding(0, 15, 0, 0)
            setTextColor(Color.DKGRAY)
        }

        card.addView(title)
        card.addView(matchLabel)
        card.addView(chart)
        card.addView(details)

        layout.addView(card)
    }
}