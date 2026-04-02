package com.adrian.farasi_wellnessapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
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



        val meditation=findViewById<Button>(R.id.meditation)

        meditation.setOnClickListener {

            val meditationIntent= Intent(applicationContext,meditation::class.java)
            startActivity(meditationIntent)
        }


        val nutrition=findViewById<Button>(R.id.nutrition)

        nutrition.setOnClickListener {

            val nutritionIntent= Intent(applicationContext,nutrition::class.java)
            startActivity(nutritionIntent)
        }


//        finding the ids from the layout
//        create a variable to store the buttons

        val recipes=findViewById<Button>(R.id.recipes)

//        calling the set onClick listener

        recipes.setOnClickListener {
//            set your intent
            val recipesIntent=Intent(applicationContext,HealthyRecipes::class.java)
            startActivity(recipesIntent)
        }
    }
}