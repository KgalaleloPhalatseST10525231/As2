package com.example.myapplication

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private var questionNumber = 0
    private var score = 0
    private var answered = false

    private val questions = QuestionBank.questions

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val txtQuestion = findViewById<TextView>(R.id.txtQuestion)
        val txtFeedback = findViewById<TextView>(R.id.txtFeedback)
        val btnHack = findViewById<Button>(R.id.btnHack)
        val btnMyth = findViewById<Button>(R.id.btnMyth)
        val btnNext = findViewById<Button>(R.id.btnNext)

        fun showQuestion() {
            txtQuestion.text = questions[questionNumber].statement
            txtFeedback.text = ""
            answered = false
        }

        fun checkAnswer(userAnswer: Boolean) {
            if (answered) return

            if (userAnswer == questions[questionNumber].answer) {
                txtFeedback.text = "Correct!"
                score++
            } else {
                txtFeedback.text = "Wrong!"
            }

            answered = true
        }

        showQuestion()

        btnHack.setOnClickListener {
            checkAnswer(true)
        }

        btnMyth.setOnClickListener {
            checkAnswer(false)
        }

        btnNext.setOnClickListener {
            if (!answered) {
                txtFeedback.text = "Choose Hack or Myth first."
                return@setOnClickListener
            }

            questionNumber++

            if (questionNumber < questions.size) {
                showQuestion()
            } else {
                val intent = Intent(this, ScoreActivity::class.java)
                intent.putExtra("score", score)
                intent.putExtra("total", questions.size)
                startActivity(intent)
                finish()
            }
        }
    }
}