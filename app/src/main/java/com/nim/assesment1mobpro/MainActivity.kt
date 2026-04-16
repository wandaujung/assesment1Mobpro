package com.nim.assesment1mobpro

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.widget.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etName = findViewById<EditText>(R.id.etName)
        val etActivity = findViewById<EditText>(R.id.etActivity)
        val rgMood = findViewById<RadioGroup>(R.id.rgMood)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {

            val name = etName.text.toString()
            val activity = etActivity.text.toString()
            val selectedMood = rgMood.checkedRadioButtonId

            // VALIDASI (rubrik no 3)
            if (name.isEmpty() || activity.isEmpty() || selectedMood == -1) {
                Toast.makeText(this, "Semua data wajib diisi!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val mood = findViewById<RadioButton>(selectedMood).text.toString()

            val intent = Intent(this, ResultActivity::class.java)
            intent.putExtra("name", name)
            intent.putExtra("activity", activity)
            intent.putExtra("mood", mood)

            startActivity(intent)
        }
    }
}