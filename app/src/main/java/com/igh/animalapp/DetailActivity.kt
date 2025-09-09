package com.igh.animalapp

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val name = intent.getStringExtra("animal_name") ?: ""
        val color = intent.getStringExtra("animal_color") ?: ""
        val habitat = intent.getStringExtra("animal_habitat") ?: ""
        val description = intent.getStringExtra("animal_description") ?: ""

        findViewById<TextView>(R.id.tvNameDetail).text = name
        findViewById<TextView>(R.id.tvColorDetail).text = "Color: $color"
        findViewById<TextView>(R.id.tvHabitatDetail).text = "Hábitat: $habitat"
        findViewById<TextView>(R.id.tvDescriptionDetail).text = description

        // Configurar botón back
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = name
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}