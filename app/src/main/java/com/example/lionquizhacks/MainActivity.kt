package com.example.lionquizhacks

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    // Simple Arrays
    private val questions = arrayOf(
        "Female lions are the primary hunters",
        "Only old people get cancer",
        "It is impossible for most people to lick their elbow",
        "You can get HIV from mosquitoes",
        "Life gets easier when you can manage your emotions better "
    )

    private val answers = arrayOf(
        true, false, true, false, true
    )

    private var currentQuestion = 0
    private var score = 0
    private val feedbackList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showWelcomeScreen()
    }

    private fun showWelcomeScreen() {
        setContentView(R.layout.activity_welcome)
        val startButton = findViewById<Button>(R.id.btnStart)
        startButton.setOnClickListener {
            currentQuestion = 0
            score = 0
            feedbackList.clear()
            showQuestionScreen()
        }
    }

    private fun showQuestionScreen() {
        setContentView(R.layout.activity_quizes)
        val questionsText = findViewById<TextView>(R.id.txtQuestions)
        val trueButton = findViewById<Button>(R.id.btntrue)
        val falseButton = findViewById<Button>(R.id.btnfalse)
        val feedback = findViewById<TextView>(R.id.txtFeedback)
        val nextButton = findViewById<Button>(R.id.btnNext)

        questionsText.text = questions[currentQuestion]
        feedback.text = ""
        var answered = false

        trueButton.setOnClickListener {
            if (!answered) {
                checkAnswer(true, feedback)
                answered = true
            }
        }

        falseButton.setOnClickListener {
            if (!answered) {
                checkAnswer(false, feedback)
                answered = true
            }
        }

        nextButton.setOnClickListener {
            currentQuestion++
            if (currentQuestion < questions.size) {
                showQuestionScreen()
            } else {
                showScoreScreen()
            }
        }
    }

    private fun checkAnswer(userAnswer: Boolean, feedback: TextView) {
        val correct = answers[currentQuestion]
        if (userAnswer == correct) {
            feedback.text = "Correct! 👌"
            score++
            feedbackList.add("Q${currentQuestion + 1}: Correct")
        } else {
            feedback.text = "Wrong! 😒"
            feedbackList.add("Q${currentQuestion + 1}: Wrong")
        }
    }

    private fun showScoreScreen() {
        setContentView(R.layout.activity_score)

        val scoreText = findViewById<TextView>(R.id.txtScore)
        val finalFeedback = findViewById<TextView>(R.id.txtFeedback)
        val reviewButton = findViewById<Button>(R.id.btnReview)
        val restartButton = findViewById<Button>(R.id.btnRestart)

        scoreText.text = "You scored $score out of ${questions.size}"
        finalFeedback.text = if (score >= 4) "Awesome! 🥳 You're a lion expert!" else "There is always room to learn more things"

        reviewButton.setOnClickListener {
            val reviewText = feedbackList.joinToString("\n")
            Toast.makeText(this, reviewText, Toast.LENGTH_LONG).show()
        }

        restartButton.setOnClickListener {
            showWelcomeScreen() 
        }
    }
}