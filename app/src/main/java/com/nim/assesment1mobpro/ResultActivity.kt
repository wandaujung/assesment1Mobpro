package com.nim.assesment1mobpro

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.*

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val tvResult = findViewById<TextView>(R.id.tvResult)
        val btnGoogle = findViewById<Button>(R.id.btnGoogle)

        val name = intent.getStringExtra("name")
        val mood = intent.getStringExtra("mood")
        val activity = intent.getStringExtra("activity")

        val recommendation = when (mood) {
            "Senang" -> "Pertahankan semangatmu!"
            "Sedih" -> "Coba dengar musik atau istirahat"
            "Capek" -> "Istirahat yang cukup"
            else -> ""
        }

        tvResult.text = "Nama: $name\nMood: $mood\nSaran: $recommendation\nAktivitas: $activity"

        // IMPLICIT INTENT (rubrik 8)
        btnGoogle.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.google.com/search?q=$activity"))
            startActivity(intent)
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}