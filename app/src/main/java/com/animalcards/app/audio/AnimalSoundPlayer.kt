package com.animalcards.app.audio

import android.content.Context
import android.media.AudioAttributes
import android.media.MediaPlayer
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

class AnimalSoundPlayer(context: Context) {

    private val appContext = context.applicationContext
    private var mediaPlayer: MediaPlayer? = null

    var isPlaying by mutableStateOf(false)
        private set

    var currentAssetPath by mutableStateOf<String?>(null)
        private set

    fun togglePlay(assetPath: String) {
        if (isPlaying && currentAssetPath == assetPath) {
            stop()
            return
        }
        play(assetPath)
    }

    fun play(assetPath: String) {
        stop()
        runCatching {
            appContext.assets.openFd(assetPath).use { afd ->
                val player = MediaPlayer().apply {
                    setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build()
                    )
                    setDataSource(afd.fileDescriptor, afd.startOffset, afd.length)
                    setOnCompletionListener {
                        stop()
                    }
                    setOnErrorListener { _, _, _ ->
                        stop()
                        true
                    }
                    prepare()
                    start()
                }
                mediaPlayer = player
                currentAssetPath = assetPath
                isPlaying = true
            }
        }.onFailure {
            stop()
        }
    }

    fun stop() {
        runCatching {
            mediaPlayer?.let { player ->
                if (player.isPlaying) {
                    player.stop()
                }
                player.reset()
                player.release()
            }
        }
        mediaPlayer = null
        currentAssetPath = null
        isPlaying = false
    }
}
