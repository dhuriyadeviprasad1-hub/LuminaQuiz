package com.allenhouse.luminaquiz

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.widget.RelativeLayout
import android.widget.VideoView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)

        val videoBackground = findViewById<VideoView>(R.id.videoBackground)

        val videoUri = Uri.parse(
            "android.resource://$packageName/${R.raw.newsplash_background}"
        )

        videoBackground.setVideoURI(videoUri)

        videoBackground.setOnPreparedListener { mediaPlayer ->
            mediaPlayer.isLooping = true
            mediaPlayer.setVolume(0f, 0f)

            // Centering logic:
            // Use RelativeLayout rules to center the VideoView. VideoView's onMeasure 
            // implementation handles scaling while maintaining the video's aspect ratio.
            val params = videoBackground.layoutParams as RelativeLayout.LayoutParams
            params.addRule(RelativeLayout.CENTER_IN_PARENT)
            params.width = RelativeLayout.LayoutParams.MATCH_PARENT
            params.height = RelativeLayout.LayoutParams.MATCH_PARENT
            videoBackground.layoutParams = params

            videoBackground.start()
        }
        MusicManager.startMusic(this)

        Handler(Looper.getMainLooper()).postDelayed({

            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()

        }, 4000)
    }
}