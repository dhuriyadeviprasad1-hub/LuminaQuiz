package com.allenhouse.luminaquiz

import android.content.Context
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import android.media.MediaPlayer
import com.google.android.material.card.MaterialCardView

class MainActivity6 : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {

        mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main6)

        loadHistory()

        findViewById<View>(R.id.btnBackHome).setOnClickListener {
            mediaPlayer.start()
            finish()
        }

        findViewById<TextView>(R.id.delete_data).setOnClickListener {
            mediaPlayer.start()
            showDeleteConfirmationDialog()
        }
    }

    private fun showDeleteConfirmationDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Delete All Data?")
        builder.setMessage("This action cannot be undone. All saved quiz history, scores, settings, and user data will be permanently removed.")
        
        builder.setPositiveButton("Delete") { _, _ ->
            deleteAllData()
        }
        
        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.dismiss()
        }
        
        builder.show()
    }

    private fun deleteAllData() {
        // 1. Clear QuizHistory SharedPreferences (The only storage used in this project)
        val sharedPref = getSharedPreferences("QuizHistory", Context.MODE_PRIVATE)
        sharedPref.edit().clear().apply()

        // 2. Refresh UI
        val container = findViewById<LinearLayout>(R.id.llHistoryContainer)
        container.removeAllViews()
        showEmpty()

        Toast.makeText(this, "All data deleted successfully", Toast.LENGTH_SHORT).show()
    }

    private fun loadHistory() {
        val sharedPref = getSharedPreferences("QuizHistory", Context.MODE_PRIVATE)
        val historyString = sharedPref.getString("history_list", "") ?: ""

        if (historyString.isEmpty()) {
            showEmpty()
        } else {
            val records = historyString.split(";")
            val container = findViewById<LinearLayout>(R.id.llHistoryContainer)

            for (record in records) {
                val fields = record.split("|")
                if (fields.size == 6) {
                    addHistoryCard(container, fields)
                }
            }
        }
    }

    private fun showEmpty() {
        val container = findViewById<LinearLayout>(R.id.llHistoryContainer)
        val tv = TextView(this)
        tv.text = "No history found. Take a quiz to see results here!"
        tv.setTextColor(android.graphics.Color.GRAY)
        tv.textSize = 18f
        tv.gravity = android.view.Gravity.CENTER
        tv.setPadding(0, 100, 0, 0)
        container.addView(tv)
    }

    private fun addHistoryCard(container: LinearLayout, fields: List<String>) {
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

        val tvHeader = TextView(this)
        tvHeader.text = "${fields[0]} - ${fields[1]}"
        tvHeader.setTextColor(android.graphics.Color.WHITE)
        tvHeader.textSize = 20f
        tvHeader.setTypeface(null, android.graphics.Typeface.BOLD)

        val tvScore = TextView(this)
        tvScore.text = "Score: ${fields[2]} / ${fields[3]} (${fields[4]}%)"
        tvScore.setTextColor(android.graphics.Color.parseColor("#4CAF50"))
        tvScore.textSize = 16f
        tvScore.setPadding(0, 8, 0, 0)

        val tvDate = TextView(this)
        tvDate.text = "Date: ${fields[5]}"
        tvDate.setTextColor(android.graphics.Color.LTGRAY)
        tvDate.textSize = 14f
        tvDate.setPadding(0, 16, 0, 0)

        layout.addView(tvHeader)
        layout.addView(tvScore)
        layout.addView(tvDate)
        
        card.addView(layout)
        container.addView(card)
    }
    
}