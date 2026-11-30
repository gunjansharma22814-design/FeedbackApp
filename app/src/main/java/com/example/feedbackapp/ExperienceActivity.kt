package com.example.feedbackapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ExperienceActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_experience)

        val spService = findViewById<Spinner>(R.id.spService)
        val rgSatisfaction = findViewById<RadioGroup>(R.id.rgSatisfaction)
        val checkBoxes = listOf(
            findViewById<CheckBox>(R.id.cbSpeed),
            findViewById<CheckBox>(R.id.cbPrice),
            findViewById<CheckBox>(R.id.cbStaff),
            findViewById<CheckBox>(R.id.cbQuality)
        )

        findViewById<Button>(R.id.btnNext2).setOnClickListener {
            if (spService.selectedItemPosition == 0) {
                Toast.makeText(this, "Please select a service", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val checkedId = rgSatisfaction.checkedRadioButtonId
            if (checkedId == -1) {
                Toast.makeText(this, "Please select your satisfaction level", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val satisfaction = findViewById<RadioButton>(checkedId).text.toString()
            val liked = checkBoxes
                .filter { it.isChecked }
                .joinToString(", ") { it.text.toString() }
                .ifEmpty { "None selected" }

            val next = Intent(this, RatingActivity::class.java).apply {
                putExtras(this@ExperienceActivity.intent)   // forward data from Screen 1
                putExtra("service", spService.selectedItem.toString())
                putExtra("satisfaction", satisfaction)
                putExtra("liked", liked)
            }
            startActivity(next)
        }
    }
}