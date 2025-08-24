package com.example.filxflax

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DashboardActivity : AppCompatActivity() {

    private lateinit var recyclerCategories: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        recyclerCategories = findViewById(R.id.recyclerCategories)

        val demoData = listOf(
            Category("Trending Now", listOf(
                Movie("Avengers", imageUrl(1), videoUrl("BigBuckBunny.mp4")),
                Movie("Deadpool", imageUrl(2), videoUrl("ElephantsDream.mp4")),
                Movie("Iron Man", imageUrl(3), videoUrl("Sintel.mp4")),
                Movie("Deadpool", imageUrl(8), videoUrl("ElephantsDream.mp4"))
            )),
            Category("Top Picks for You", listOf(
                Movie("Loki", imageUrl(4), videoUrl("BigBuckBunny.mp4")),
                Movie("Spider man", imageUrl(5), videoUrl("ElephantsDream.mp4")),
                Movie("Dr.Strange", imageUrl(6), videoUrl("Sintel.mp4")),
                Movie("Wakanda Forever", imageUrl(11), videoUrl("BigBuckBunny.mp4"))
            )),
            Category("Action Movies", listOf(
                Movie("F10", imageUrl(7), videoUrl("BigBuckBunny.mp4")),
                Movie("Dune", imageUrl(8), videoUrl("ElephantsDream.mp4")),
                Movie("Spectre", imageUrl(9), videoUrl("Sintel.mp4"))
            )),
            Category("Shubham's Favorite", listOf(
                Movie("Age of Ultron", imageUrl(4), videoUrl("BigBuckBunny.mp4")),
                Movie("Infinity War", imageUrl(5), videoUrl("ElephantsDream.mp4")),
                Movie("Batman", imageUrl(6), videoUrl("Sintel.mp4")),
                Movie("Iron Man", imageUrl(12), videoUrl("Sintel.mp4"))
            ))
        )


        recyclerCategories.layoutManager = LinearLayoutManager(this)
        recyclerCategories.adapter = CategoryAdapter(demoData)
    }
}