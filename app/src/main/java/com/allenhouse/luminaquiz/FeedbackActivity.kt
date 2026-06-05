package com.allenhouse.luminaquiz

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.database.FirebaseDatabase

class FeedbackActivity : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer
    private lateinit var btnSubmit: Button
    private lateinit var llLoading: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_feedback)

        mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etEmail = findViewById<EditText>(R.id.etFeedbackEmail)
        val rbRating = findViewById<RatingBar>(R.id.rbFeedbackRating)
        val spinner = findViewById<Spinner>(R.id.spinnerFeatures)
        val etSuggestions = findViewById<EditText>(R.id.etSuggestions)
        btnSubmit = findViewById(R.id.btnSubmitFeedback)
        val btnBack = findViewById<Button>(R.id.btnFeedbackBack)
        llLoading = findViewById(R.id.llLoadingFeedback)

        // Setup Spinner
        val features = arrayOf("Quiz System", "UI Design", "Categories", "Performance", "Animations")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, features)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        btnBack.setOnClickListener {
            mediaPlayer.start()
            finish()
        }

        btnSubmit.setOnClickListener {
            mediaPlayer.start()
            val email = etEmail.text.toString().trim()
            val rating = rbRating.rating.toInt()
            val likedFeature = spinner.selectedItem.toString()
            val suggestion = etSuggestions.text.toString().trim()

            if (email.isEmpty()) {
                Toast.makeText(this, "Please enter your email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (rating == 0) {
                Toast.makeText(this, "Please select a rating", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Disable button and show loading
            btnSubmit.isEnabled = false
            llLoading.visibility = android.view.View.VISIBLE

            submitFeedback(email, rating, likedFeature, suggestion)
        }
    }

    private fun submitFeedback(email: String, rating: Int, feature: String, suggestion: String) {
        val database = FirebaseDatabase.getInstance().getReference("feedback")
        val feedbackId = database.push().key

        val feedbackMap = mapOf(
            "email" to email,
            "rating" to rating,
            "likedFeature" to feature,
            "suggestion" to suggestion,
            "timestamp" to System.currentTimeMillis()
        )

        if (feedbackId != null) {
            database.child(feedbackId).setValue(feedbackMap)
                .addOnSuccessListener {
                    llLoading.visibility = android.view.View.GONE
                    Toast.makeText(this, "Thank you for your feedback!", Toast.LENGTH_LONG).show()
                    val intent = Intent(this, MainActivity::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    startActivity(intent)
                    finish()
                }
                .addOnFailureListener {
                    llLoading.visibility = android.view.View.GONE
                    btnSubmit.isEnabled = true
                    Toast.makeText(this, "Failed to send feedback. Try again.", Toast.LENGTH_SHORT).show()
                }
        }
    }
}