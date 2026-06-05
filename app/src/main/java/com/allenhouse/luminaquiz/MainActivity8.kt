package com.allenhouse.luminaquiz

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.media.MediaPlayer

class MainActivity8 : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {

        mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)

        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main8)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }
        val backtohome = findViewById<com.google.android.material.button.MaterialButton>(R.id.backtohome)

        backtohome.setOnClickListener {

            mediaPlayer.start()

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
        // Future enhancements can be added here:
        // - Back button
        // - FAQ section
        // - Contact support button
        // - Video tutorial button
    }
}