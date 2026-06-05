package com.allenhouse.luminaquiz

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import android.media.MediaPlayer

class MainActivity5 : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main5)

        mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)

        val questions = intent.getStringArrayListExtra("REVIEW_QUESTIONS")
        val userAnswers = intent.getStringArrayListExtra("REVIEW_USER_ANSWERS")
        val correctAnswers = intent.getStringArrayListExtra("REVIEW_CORRECT_ANSWERS")

        if (questions != null && userAnswers != null && correctAnswers != null) {
            setupReview(questions, userAnswers, correctAnswers)
        }

        val btnSave = findViewById<Button>(R.id.btnSaveHighScore)
        btnSave.setOnClickListener {

            mediaPlayer.start()

            showSaveDialog()
        }
    }

    private fun setupReview(questions: List<String>, userAns: List<String>, correctAns: List<String>) {
        val container = findViewById<LinearLayout>(R.id.llReviewContainer)

        mediaPlayer.start()

        for (i in questions.indices) {
            val card = MaterialCardView(this)
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(0, 0, 0, 32)
            card.layoutParams = params
            card.radius = 40f
            card.setCardBackgroundColor(android.graphics.Color.parseColor("#99000000"))
            card.strokeWidth = 2
            card.strokeColor = android.graphics.Color.parseColor("#33FFFFFF")

            val layout = LinearLayout(this)
            layout.orientation = LinearLayout.VERTICAL
            layout.setPadding(48, 48, 48, 48)

            val tvQuest = TextView(this)
            tvQuest.text = "Q${i + 1}: ${questions[i]}"
            tvQuest.setTextColor(android.graphics.Color.WHITE)
            tvQuest.textSize = 18f
            tvQuest.setTypeface(null, android.graphics.Typeface.BOLD)

            val tvUser = TextView(this)
            tvUser.text = "Your Answer: ${userAns[i]}"
            tvUser.setTextColor(android.graphics.Color.LTGRAY)
            tvUser.setPadding(0, 16, 0, 0)

            val tvCorrect = TextView(this)
            tvCorrect.text = "Correct Answer: ${correctAns[i]}"
            tvCorrect.setTextColor(android.graphics.Color.WHITE)
            tvCorrect.setPadding(0, 8, 0, 0)

            val tvResult = TextView(this)
            if (userAns[i] == correctAns[i]) {
                tvResult.text = "Result: ✅ Correct"
                tvResult.setTextColor(android.graphics.Color.GREEN)
            } else {
                tvResult.text = "Result: ❌ Wrong"
                tvResult.setTextColor(android.graphics.Color.RED)
            }
            tvResult.setPadding(0, 16, 0, 0)
            tvResult.setTypeface(null, android.graphics.Typeface.BOLD)

            layout.addView(tvQuest)
            layout.addView(tvUser)
            layout.addView(tvCorrect)
            layout.addView(tvResult)
            
            card.addView(layout)
            container.addView(card)
        }
    }

    private fun showSaveDialog() {
        mediaPlayer.start()
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Save Result")
        builder.setMessage("Do you want to save this quiz result to High Scores and History?")
        
        builder.setPositiveButton("Yes") { _, _ ->
            saveResult()
        }
        
        builder.setNegativeButton("No") { dialog, _ ->
            dialog.dismiss()
        }
        
        builder.show()
    }

    private fun saveResult() {
        val sharedPref = getSharedPreferences("QuizHistory", Context.MODE_PRIVATE)
        val editor = sharedPref.edit()

        val name = intent.getStringExtra("USER_NAME") ?: "User"
        val cat = intent.getStringExtra("CATEGORY") ?: "GK"
        val score = intent.getIntExtra("SCORE", 0)
        val total = intent.getIntExtra("TOTAL", 0)
        val pct = intent.getIntExtra("PERCENTAGE", 0)
        
        val date = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date())

        val record = "$name|$cat|$score|$total|$pct|$date"
        val history = sharedPref.getString("history_list", "") ?: ""
        
        val updatedHistory = if (history.isEmpty()) record else record + ";" + history

        editor.putString("history_list", updatedHistory)
        editor.apply()

        Toast.makeText(this, "Result saved!", Toast.LENGTH_SHORT).show()
        
        val intent = Intent(this, MainActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
        startActivity(intent)
    }
}