package vcmsa.projects.lifehackquiz

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var questionIndex = 0
    private var score = 0

    private val questions = arrayOf(
        "Turning off notifications improves focus",
        "Coffee helps you sleep",
        "Phones improve sleep before bed"
    )

    private val answers = arrayOf(
        true, false, false
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(40, 40, 40, 40)

        val questionText = TextView(this)
        val feedback = TextView(this)
        val btnTrue = Button(this)
        val btnFalse = Button(this)
        val btnNext = Button(this)

        btnTrue.text = "True"
        btnFalse.text = "False"
        btnNext.text = "Next"

        layout.addView(questionText)
        layout.addView(btnTrue)
        layout.addView(btnFalse)
        layout.addView(feedback)
        layout.addView(btnNext)

        setContentView(layout)

        fun showQuestion() {
            questionText.text = questions[questionIndex]
            feedback.text = ""
        }

        fun checkAnswer(user: Boolean) {
            if (user == answers[questionIndex]) {
                feedback.text = "Correct"
                score++
            } else {
                feedback.text = "Wrong"
            }
        }

        showQuestion()

        btnTrue.setOnClickListener { checkAnswer(true) }
        btnFalse.setOnClickListener { checkAnswer(false) }

        btnNext.setOnClickListener {
            questionIndex++

            if (questionIndex < questions.size) {
                showQuestion()
            } else {
                questionText.text = "Final Score: $score / ${questions.size}"
                feedback.text = "Done!"
            }
        }
    }
}

