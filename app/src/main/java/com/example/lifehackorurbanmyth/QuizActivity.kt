package com.example.lifehackorurbanmyth

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

data class Flashcard(val text: String, val isHack: Boolean, val feedback: String)

class QuizActivity : AppCompatActivity() {
    private val questions = listOf(
        Flashcard("Use 'Ctrl+Shift+T' to reopen a closed tab.", true, "Hack! Absolute time-saver."),
        Flashcard("Putting a wet phone in rice dries it out.", false, "Myth! Use a fan or silica gel instead."),
        Flashcard("Microwaving a sponge for 60s kills 99% of bacteria.", true, "Hack! Great for sanitizing."),
        Flashcard("Toothpaste fixes deep scratches on a car.", false, "Myth! It actually damages the clear coat."),
        Flashcard("Windows + V opens your clipboard history.", true, "Hack! Keeps your last 25 copies.")
    )

    private var currentIndex = 0
    private var score = 0
    private val history = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)
        updateUI()

        findViewById<Button>(R.id.btnHack).setOnClickListener { checkAnswer(true) }
        findViewById<Button>(R.id.btnMyth).setOnClickListener { checkAnswer(false) }
        findViewById<Button>(R.id.btnNext).setOnClickListener {
            if (currentIndex < questions.size - 1) {
                currentIndex++
                updateUI()
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("SCORE", score)
                intent.putStringArrayListExtra("HISTORY", history)
                startActivity(intent)
                finish()
            }
        }
    }

    private fun updateUI() {
        findViewById<TextView>(R.id.tvQuestion).text = questions[currentIndex].text
        findViewById<TextView>(R.id.tvFeedback).text = ""
        findViewById<Button>(R.id.btnNext).visibility = View.INVISIBLE
        findViewById<Button>(R.id.btnHack).isEnabled = true
        findViewById<Button>(R.id.btnMyth).isEnabled = true
    }

    private fun checkAnswer(userSelectedHack: Boolean) {
        val current = questions[currentIndex]
        val isCorrect = userSelectedHack == current.isHack
        if (isCorrect) score++
        
        history.add("${current.text}\nResult: ${if(isCorrect) "Correct" else "Wrong"}\n")
        findViewById<TextView>(R.id.tvFeedback).text = current.feedback
        findViewById<Button>(R.id.btnNext).visibility = View.VISIBLE
        findViewById<Button>(R.id.btnHack).isEnabled = false
        findViewById<Button>(R.id.btnMyth).isEnabled = false
    }
}