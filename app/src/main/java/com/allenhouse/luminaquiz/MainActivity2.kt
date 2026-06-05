package com.allenhouse.luminaquiz

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.card.MaterialCardView
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.ktx.Firebase

class MainActivity2 : AppCompatActivity() {

    private var userName = ""
    private lateinit var firebaseAnalytics: FirebaseAnalytics

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        firebaseAnalytics = Firebase.analytics

        userName = intent.getStringExtra("USER_NAME") ?: "User"

        val cardGK = findViewById<MaterialCardView>(R.id.cardGK)
        val cardScience = findViewById<MaterialCardView>(R.id.cardScience)
        val cardSports = findViewById<MaterialCardView>(R.id.cardSports)
        val cardTech = findViewById<MaterialCardView>(R.id.cardTech)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)

        cardGK.setOnClickListener {  startQuiz("General Knowledge")
            mediaPlayer.start() }
        cardScience.setOnClickListener { startQuiz("Science")
            mediaPlayer.start() }
        cardSports.setOnClickListener { startQuiz("Sports")
            mediaPlayer.start() }
        cardTech.setOnClickListener { startQuiz("Technology")
            mediaPlayer.start() }

        btnBack.setOnClickListener {
            mediaPlayer.start()
            finish()
        }
    }

    private fun startQuiz(category: String) {
        val bundle = Bundle()
        bundle.putString("category", category)
        firebaseAnalytics.logEvent("category_selected", bundle)

        val intent = Intent(this, MainActivity3::class.java)
        intent.putExtra("CATEGORY", category)
        intent.putExtra("USER_NAME", userName)
        startActivity(intent)
    }
}