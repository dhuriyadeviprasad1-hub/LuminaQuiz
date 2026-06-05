package com.allenhouse.luminaquiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.media.MediaPlayer
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputLayout
import com.google.firebase.crashlytics.FirebaseCrashlytics

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)  
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        FirebaseCrashlytics.getInstance().log("MainActivity started")
        // To test Crashlytics, uncomment the following line and run the app:
        //throw RuntimeException("Test Crash")

        val etName = findViewById<EditText>(R.id.etName)
        val nameInputLayout = findViewById<TextInputLayout>(R.id.nameInputLayout)
        val btnStart = findViewById<MaterialCardView>(R.id.btnStart)
        val btnHighScore = findViewById<Button>(R.id.btnHighScore)
        val btnExit = findViewById<Button>(R.id.btnExit)
        val btninfo = findViewById<TextView>(R.id.app_info)
        val questionMark = findViewById<TextView>(R.id.question_mark)
        val sound_icon = findViewById<TextView>(R.id.fullsoundon)

        // Function to update the sound icon based on music state
        fun updateSoundIcon() {
            if (MusicManager.isMusicPlaying()) {
                sound_icon.setCompoundDrawablesWithIntrinsicBounds(R.drawable.sound_max_svgrepo_com, 0, 0, 0)
            } else {
                sound_icon.setCompoundDrawablesWithIntrinsicBounds(R.drawable.mute_alt_svgrepo_com, 0, 0, 0)
            }
        }

        // Set initial icon state
        updateSoundIcon()

        val mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)

        btnStart.setOnClickListener {
            val name = etName.text.toString()
            if (name.isNotEmpty()) {
                val intent = Intent(this, MainActivity2::class.java)
                intent.putExtra("USER_NAME", name)
                mediaPlayer.start()
                startActivity(intent)
            } else {
                nameInputLayout.error = "Please enter your name"
            }
        }

        btnHighScore.setOnClickListener {
            mediaPlayer.start()
            val intent = Intent(this, MainActivity6::class.java)
            startActivity(intent)
        }

        btnExit.setOnClickListener {

            mediaPlayer.start()

            MusicManager.stopMusic()
            finishAffinity()
            finish()
        }

        btninfo.setOnClickListener {
            mediaPlayer.start()
            val intent = Intent(this, MainActivity7::class.java)
            startActivity(intent)
        }

        questionMark.setOnClickListener {
            mediaPlayer.start()
            val intent = Intent(this, MainActivity8::class.java)
            startActivity(intent)
        }

        sound_icon.setOnClickListener {
            if (MusicManager.isMusicPlaying()) {
                MusicManager.stopMusic()
            } else {
                MusicManager.startMusic(this)
            }
            updateSoundIcon()
        }
    }
}