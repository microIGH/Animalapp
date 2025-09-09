package com.igh.animalapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)

        val animals = listOf(
            Animal(1, "León", "Amarillo", "Sabana", "El rey de la selva"),
            Animal(2, "Tigre", "Naranja", "Selva", "Felino rayado"),
            Animal(3, "Elefante", "Gris", "Sabana", "Mamífero gigante"),
            Animal(4, "Jirafa", "Amarillo", "Sabana", "Cuello muy largo"),
            Animal(5, "Panda", "Blanco y Negro", "Bosque", "Come bambú")
        )

        val adapter = AnimalAdapter(animals) { animal ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("animal_id", animal.id)
            intent.putExtra("animal_name", animal.name)
            intent.putExtra("animal_color", animal.color)
            intent.putExtra("animal_habitat", animal.habitat)
            intent.putExtra("animal_description", animal.description)
            startActivity(intent)
        }

        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        recyclerView.addItemDecoration(object : RecyclerView.ItemDecoration() {
            override fun getItemOffsets(outRect: android.graphics.Rect, view: android.view.View, parent: RecyclerView, state: RecyclerView.State) {
                outRect.bottom = 6
            }
        })
    }
}