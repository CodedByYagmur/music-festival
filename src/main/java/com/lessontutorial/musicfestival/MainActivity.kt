package com.lessontutorial.musicfestival

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        val prefs = getSharedPreferences("festival_prefs", Context.MODE_PRIVATE)
        val liked = prefs.getStringSet("liked_artists", emptySet()).orEmpty().toMutableSet()
        val items = FestivalRepository().getItems()

        for (item in items) {
            when (item) {
                is FestivalItem.Headliner -> item.isLiked = item.name in liked
                is FestivalItem.Artist -> item.isLiked = item.name in liked
                is FestivalItem.DayHeader -> Unit
            }
        }

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val grid = GridLayoutManager(this, 2)
        grid.spanSizeLookup = object : GridLayoutManager.SpanSizeLookup() {
            override fun getSpanSize(position: Int): Int = when (items[position]) {
                is FestivalItem.DayHeader, is FestivalItem.Headliner -> 2
                is FestivalItem.Artist -> 1
            }
        }
        recyclerView.layoutManager = grid
        recyclerView.adapter = FestivalAdapter(items) { name, stage ->
            liked.add(name)
            prefs.edit().putStringSet("liked_artists", liked.toSet()).apply()
            Toast.makeText(this, getString(R.string.like_message, name, stage), Toast.LENGTH_SHORT).show()
        }
    }
}
