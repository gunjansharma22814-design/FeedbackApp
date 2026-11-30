package com.example.feedbackapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RatingBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat

class RatingActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_rating)

        val ratingBar = findViewById<RatingBar>(R.id.ratingBar)
        val swRecommend = findViewById<SwitchCompat>(R.id.swRecommend)
        val etComments = findViewById<EditText>(R.id.etComments)

        findViewById<Button>(R.id.btnSubmit).setOnClickListener {
            if (ratingBar.rating == 0f) {
                Toast.makeText(this, "Please give a rating", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val comments = etComments.text.toString().trim()

            val next = Intent(this, SummaryActivity::class.java).apply {
                putExtras(this@RatingActivity.intent)   // forward data from Screens 1 and 2
                putExtra("rating", ratingBar.rating)
                putExtra("recommend", if (swRecommend.isChecked) "Yes" else "No")
                putExtra("comments", comments.ifEmpty { "No comments" })
            }
            startActivity(next)
        }
    }
}