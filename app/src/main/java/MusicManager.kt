package com.allenhouse.luminaquiz

import android.content.Context
import android.media.MediaPlayer

object MusicManager {

    private var mediaPlayer: MediaPlayer? = null

    fun startMusic(context: Context) {
        if (mediaPlayer == null) {
            mediaPlayer = MediaPlayer.create(
                context.applicationContext,
                R.raw.lumia_quiz_roi_backgroundmusic
            )

            mediaPlayer?.isLooping = true
            mediaPlayer?.setVolume(0.4f, 0.4f)
            mediaPlayer?.start()
        }
    }

    fun stopMusic() {
        mediaPlayer?.stop()
        mediaPlayer?.release()
        mediaPlayer = null
    }

    fun pauseMusic() {
        mediaPlayer?.pause()
    }

    fun isMusicPlaying(): Boolean {
        return mediaPlayer?.isPlaying ?: false
    }

    fun resumeMusic(context: Context) {
        if (mediaPlayer == null) {
            startMusic(context)
        } else {
            mediaPlayer?.start()
        }
    }
}