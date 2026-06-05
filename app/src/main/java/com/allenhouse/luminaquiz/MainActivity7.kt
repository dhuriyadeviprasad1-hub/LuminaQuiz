package com.allenhouse.luminaquiz

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.text.HtmlCompat
import android.widget.TextView
import android.media.MediaPlayer
import com.allenhouse.luminaquiz.MainActivity8

class MainActivity7 : AppCompatActivity() {

    private lateinit var mediaPlayer: MediaPlayer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        mediaPlayer = MediaPlayer.create(this, R.raw.ui_pop_sound)
        setContentView(R.layout.activity_main7)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val infotxt = findViewById<TextView>(R.id.tvAbout)
        val linkedinlink = findViewById<TextView>(R.id.tvLinkedIn)
        val gethublink = findViewById<TextView>(R.id.tvGithub)

        // Using HtmlCompat for better compatibility and correct HTML parsing
        val htmlContent = getString(R.string.about_app_text)
        infotxt.text = HtmlCompat.fromHtml(htmlContent, HtmlCompat.FROM_HTML_MODE_LEGACY)

        linkedinlink.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://www.linkedin.com/in/devi-prasad-dhuriya-12aa273b1/")
            )
            startActivity(intent)
        }

        val back_to_home = findViewById<com.google.android.material.button.MaterialButton>(R.id.back_to_home)
        val btnGiveFeedback = findViewById<com.google.android.material.button.MaterialButton>(R.id.btnGiveFeedback)

        btnGiveFeedback.setOnClickListener {
            mediaPlayer.start()
            val intent = Intent(this, FeedbackActivity::class.java)
            startActivity(intent)
        }

        back_to_home.setOnClickListener {
            mediaPlayer.start()

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        gethublink.setOnClickListener {
            val intent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://github.com/dhuriyadeviprasad1-hub")
            )
            startActivity(intent)
        }

    }
}