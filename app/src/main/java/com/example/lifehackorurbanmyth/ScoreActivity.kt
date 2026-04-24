package com.example.lifehackorurbanmyth

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ScoreActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_score)

        val finalScore = intent.getIntExtra("SCORE", 0)
        val historyList = intent.getStringArrayListExtra("HISTORY")

        findViewById<TextView>(R.id.tvFinalScore).text = "Score: $finalScore / 5"
        findViewById<TextView>(R.id.tvPersonalFeedback).text = if (finalScore >= 4) "Master Hacker!" else "Stay Safe Online!"
        findViewById<TextView>(R.id.tvReviewList).text = historyList?.joinToString("\n")

        val restartButton = findViewById<Button>(R.id.restartButton)
        restartButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
            finish()
        }
    }
}