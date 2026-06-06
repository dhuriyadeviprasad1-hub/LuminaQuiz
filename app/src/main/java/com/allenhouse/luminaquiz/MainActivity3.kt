package com.allenhouse.luminaquiz

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.google.firebase.ktx.Firebase

class MainActivity3 : AppCompatActivity() {

    private lateinit var questionList: List<Question>
    private var currentIndex = 0

    private var score = 0
    private var correctCount = 0
    private var wrongCount = 0
    private var category = ""
    private var userName = ""
    private var questionCount = 5
    private lateinit var firebaseAnalytics: FirebaseAnalytics

    private val userAnsList = ArrayList<String>()
    private val questTextList = ArrayList<String>()
    private val correctAnsList = ArrayList<String>()

    private lateinit var tvCategory: TextView
    private lateinit var tvProgress: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var rgOptions: RadioGroup
    private lateinit var rb1: RadioButton
    private lateinit var rb2: RadioButton
    private lateinit var rb3: RadioButton
    private lateinit var rb4: RadioButton
    private lateinit var btnNext: Button

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main3)

        mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)

        category = intent.getStringExtra("CATEGORY") ?: "General Knowledge"
        userName = intent.getStringExtra("USER_NAME") ?: "User"
        questionCount = intent.getIntExtra("QUESTION_COUNT", 5)

        FirebaseCrashlytics.getInstance().log("Quiz started for category: $category with $questionCount questions")

        firebaseAnalytics = Firebase.analytics
        val bundle = Bundle()
        bundle.putString("category", category)
        bundle.putInt("question_count", questionCount)
        firebaseAnalytics.logEvent("quiz_started", bundle)

        tvCategory = findViewById(R.id.tvCategoryName)
        tvProgress = findViewById(R.id.tvQuestionProgress)
        tvQuestion = findViewById(R.id.tvQuestionText)
        rgOptions = findViewById(R.id.rgOptions)
        rb1 = findViewById(R.id.rbOption1)
        rb2 = findViewById(R.id.rbOption2)
        rb3 = findViewById(R.id.rbOption3)
        rb4 = findViewById(R.id.rbOption4)
        btnNext = findViewById(R.id.btnNext)

        tvCategory.text = category
        questionList = QuestionBank.getQuestions(category, questionCount)

        showQuestion()

        btnNext.setOnClickListener {

            mediaPlayer.start()

            val selectedId = rgOptions.checkedRadioButtonId

            if (selectedId == -1) {
                Toast.makeText(
                    this,
                    "Please select an answer",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                saveReviewData(selectedId)
                checkAnswer(selectedId)

                if (currentIndex < questionList.size - 1) {
                    currentIndex++
                    showQuestion()
                } else {
                    mediaPlayer.start()
                    finishQuiz()
                }
            }
        }
    }

    private fun showQuestion() {
        val q = questionList[currentIndex]

        tvProgress.text = "${currentIndex + 1} / ${questionList.size}"
        tvQuestion.text = q.questionText

        rb1.text = q.option1
        rb2.text = q.option2
        rb3.text = q.option3
        rb4.text = q.option4

        rgOptions.clearCheck()

        if (currentIndex == questionList.size - 1) {
            btnNext.text = "Finish"
        } else {
            btnNext.text = "Next"
        }
    }

    private fun saveReviewData(selectedId: Int) {
        val q = questionList[currentIndex]
        val selectedRb = findViewById<RadioButton>(selectedId)

        questTextList.add(q.questionText)
        userAnsList.add(selectedRb.text.toString())

        val correct = when (q.correctAnswer) {
            1 -> q.option1
            2 -> q.option2
            3 -> q.option3
            4 -> q.option4
            else -> ""
        }

        correctAnsList.add(correct)
    }

    private fun checkAnswer(selectedId: Int) {
        val q = questionList[currentIndex]

        val selectedIdx = when (selectedId) {
            R.id.rbOption1 -> 1
            R.id.rbOption2 -> 2
            R.id.rbOption3 -> 3
            R.id.rbOption4 -> 4
            else -> 0
        }

        if (selectedIdx == q.correctAnswer) {
            score++
            correctCount++
        } else {
            wrongCount++
        }
    }

    private fun finishQuiz() {
        val bundle = Bundle()
        bundle.putInt("score", score)
        bundle.putString("category", category)
        bundle.putInt("question_count", questionCount)
        firebaseAnalytics.logEvent("quiz_completed", bundle)

        val intent = Intent(this, MainActivity4::class.java)

        intent.putExtra("SCORE", score)
        intent.putExtra("TOTAL", questionList.size)
        intent.putExtra("CORRECT", correctCount)
        intent.putExtra("WRONG", wrongCount)
        intent.putExtra("CATEGORY", category)
        intent.putExtra("USER_NAME", userName)

        intent.putStringArrayListExtra(
            "REVIEW_QUESTIONS",
            questTextList
        )
        intent.putStringArrayListExtra(
            "REVIEW_USER_ANSWERS",
            userAnsList
        )
        intent.putStringArrayListExtra(
            "REVIEW_CORRECT_ANSWERS",
            correctAnsList
        )

        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        if (::mediaPlayer.isInitialized) {
            mediaPlayer.release()
        }
        super.onDestroy()
    }
}