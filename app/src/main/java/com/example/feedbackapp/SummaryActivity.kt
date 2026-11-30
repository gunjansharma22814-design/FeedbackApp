package com.example.feedbackapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SummaryActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_summary)

        val b = intent.extras
        if (b == null) {
            finish()
            return
        }

        val summary = """
            Name: ${b.getString("name")}
            Email: ${b.getString("email")}
            Phone: ${b.getString("phone")}

            Service: ${b.getString("service")}
            Satisfaction: ${b.getString("satisfaction")}
            Liked: ${b.getString("liked")}

            Rating: ${b.getFloat("rating")} / 5
            Would recommend: ${b.getString("recommend")}
            Comments: ${b.getString("comments")}
        """.trimIndent()

        findViewById<TextView>(R.id.tvSummary).text = summary

        findViewById<Button>(R.id.btnNew).setOnClickListener {
            val i = Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            }
            startActivity(i)
            finish()
        }
    }
}