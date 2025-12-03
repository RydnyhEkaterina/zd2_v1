package com.example.wearr

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import com.squareup.picasso.Picasso

class MoviesScreenActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_movies_screen)

        loadSeries()
    }

    private fun loadSeries() {
        val seriesList = listOf(
            Series("The Witcher", "https://m.media-amazon.com/images/M/MV5BN2FiOWU4YzYtMzUwMS00MTY1LWI2MDAtOTU5NTJmNDVmMDNhXkEyXkFqcGdeQXVyMDM2NDM2MQ@@._V1_.jpg"),
            Series("Jessica Jones", "https://m.media-amazon.com/images/M/MV5BYzA2N2IxMDQtYjJmZC00N2RhLTg0ZTQtMjE3M2NiODk1MjQyXkEyXkFqcGdeQXVyMTkxNjUyNQ@@._V1_.jpg"),
            Series("The Magicians", "https://m.media-amazon.com/images/M/MV5BMjE1MDI2NzQ5OF5BMl5BanBnXkFtZTgwNTEzMjA1NjM@._V1_.jpg")
        )

        seriesList.forEach { series ->
            showSeries(series)
        }
    }

    private fun showSeries(series: Series) {
        val container = findViewById<LinearLayout>(R.id.container)

        val seriesContainer = LinearLayout(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 0, 0, 30)
            }
            orientation = LinearLayout.VERTICAL
        }

        val titleView = TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(20, 10, 20, 10)
            }
            text = series.title
            textSize = 20f
            setTextColor(getColor(android.R.color.white))
        }

        val lineView = TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                2
            ).apply {
                setMargins(20, 0, 20, 10)
            }
            setBackgroundColor(getColor(android.R.color.darker_gray))
        }

        val imageView = ImageView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                212,
                390
            ).apply {
                setMargins(20, 0, 20, 0)
            }
            scaleType = ImageView.ScaleType.FIT_CENTER
            contentDescription = "Постер сериала: ${series.title}"
        }

        Picasso.get()
            .load(series.posterUrl)
            .placeholder(android.R.color.darker_gray)
            .error(android.R.color.holo_red_dark)
            .into(imageView)

        seriesContainer.addView(titleView)
        seriesContainer.addView(lineView)
        seriesContainer.addView(imageView)

        container.addView(seriesContainer)
    }

    data class Series(
        val title: String,
        val posterUrl: String
    )
}