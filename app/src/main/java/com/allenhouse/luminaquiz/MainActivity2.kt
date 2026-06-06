package com.allenhouse.luminaquiz

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButtonToggleGroup
import com.google.android.material.card.MaterialCardView
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.analytics.ktx.analytics
import com.google.firebase.ktx.Firebase

class MainActivity2 : AppCompatActivity() {

    private var userName = ""
    private lateinit var firebaseAnalytics: FirebaseAnalytics
    private lateinit var toggleQuestionCount: MaterialButtonToggleGroup

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        firebaseAnalytics = Firebase.analytics

        userName = intent.getStringExtra("USER_NAME") ?: "User"

        toggleQuestionCount = findViewById(R.id.toggleQuestionCount)

        val cardGK = findViewById<MaterialCardView>(R.id.cardGK)
        val cardScience = findViewById<MaterialCardView>(R.id.cardScience)
        val cardSports = findViewById<MaterialCardView>(R.id.cardSports)
        val cardTech = findViewById<MaterialCardView>(R.id.cardTech)
        val cardHistory = findViewById<MaterialCardView>(R.id.cardHistory)
        val cardMaths = findViewById<MaterialCardView>(R.id.cardMaths)
        val cardAnimeGaming = findViewById<MaterialCardView>(R.id.cardAnimeGaming)
        val cardMovies = findViewById<MaterialCardView>(R.id.cardMovies)
        
        val btnBack = findViewById<Button>(R.id.btnBack)

        val mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)

        cardGK.setOnClickListener { 
            mediaPlayer.start()
            startQuiz("General Knowledge") 
        }
        cardScience.setOnClickListener { 
            mediaPlayer.start()
            startQuiz("Science") 
        }
        cardSports.setOnClickListener { 
            mediaPlayer.start()
            startQuiz("Sports") 
        }
        cardTech.setOnClickListener { 
            mediaPlayer.start()
            startQuiz("Technology") 
        }
        cardHistory.setOnClickListener { 
            mediaPlayer.start()
            startQuiz("History") 
        }
        cardMaths.setOnClickListener { 
            mediaPlayer.start()
            startQuiz("Mathematics") 
        }
        cardAnimeGaming.setOnClickListener { 
            mediaPlayer.start()
            startQuiz("Anime & Gaming") 
        }
        cardMovies.setOnClickListener { 
            mediaPlayer.start()
            startQuiz("Movies & Entertainment") 
        }

        btnBack.setOnClickListener {
            mediaPlayer.start()
            finish()
        }
    }

    private fun startQuiz(category: String) {
        val count = when (toggleQuestionCount.checkedButtonId) {
            R.id.btn10 -> 10
            R.id.btn20 -> 20
            else -> 5
        }

        val bundle = Bundle()
        bundle.putString("category", category)
        bundle.putInt("question_count", count)
        firebaseAnalytics.logEvent("category_selected", bundle)

        val intent = Intent(this, MainActivity3::class.java)
        intent.putExtra("CATEGORY", category)
        intent.putExtra("USER_NAME", userName)
        intent.putExtra("QUESTION_COUNT", count)
        startActivity(intent)
    }
}