package com.allenhouse.luminaquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import android.media.MediaPlayer
import androidx.appcompat.app.AppCompatActivity

class MainActivity4 : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main4)

        mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)

        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)
        val correct = intent.getIntExtra("CORRECT", 0)
        val wrong = intent.getIntExtra("WRONG", 0)
        val category = intent.getStringExtra("CATEGORY") ?: ""
        val userName = intent.getStringExtra("USER_NAME") ?: ""
        
        val reviewQuest = intent.getStringArrayListExtra("REVIEW_QUESTIONS")
        val reviewUserAns = intent.getStringArrayListExtra("REVIEW_USER_ANSWERS")
        val reviewCorrectAns = intent.getStringArrayListExtra("REVIEW_CORRECT_ANSWERS")

        val percentage = if (total > 0) (score * 100) / total else 0

        val tvFinalScore = findViewById<TextView>(R.id.tvFinalScore)
        val tvCorrect = findViewById<TextView>(R.id.tvCorrectAnswers)
        val tvWrong = findViewById<TextView>(R.id.tvWrongAnswers)
        val tvPercent = findViewById<TextView>(R.id.tvPercentage)
        val btnRetry = findViewById<Button>(R.id.btnRetry)
        val btnReview = findViewById<Button>(R.id.btnReview)
        val btnHome = findViewById<Button>(R.id.btnHome)

        tvFinalScore.text = getString(R.string.result_score, score, total)
        tvCorrect.text = getString(R.string.result_correct, correct)
        tvWrong.text = getString(R.string.result_wrong, wrong)
        tvPercent.text = getString(R.string.result_percentage, percentage)

        btnRetry.setOnClickListener {

            mediaPlayer.start()

            val intent = Intent(this, MainActivity3::class.java)
            intent.putExtra("CATEGORY", category)
            intent.putExtra("USER_NAME", userName)
            startActivity(intent)
            finish()
        }

        btnReview.setOnClickListener {

            mediaPlayer.start()

            val intent = Intent(this, MainActivity5::class.java)
            intent.putStringArrayListExtra("REVIEW_QUESTIONS", reviewQuest)
            intent.putStringArrayListExtra("REVIEW_USER_ANSWERS", reviewUserAns)
            intent.putStringArrayListExtra("REVIEW_CORRECT_ANSWERS", reviewCorrectAns)
            intent.putExtra("SCORE", score)
            intent.putExtra("TOTAL", total)
            intent.putExtra("PERCENTAGE", percentage)
            intent.putExtra("CATEGORY", category)
            intent.putExtra("USER_NAME", userName)
            startActivity(intent)
        }

        btnHome.setOnClickListener {

            mediaPlayer.start()

            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }
    }
}