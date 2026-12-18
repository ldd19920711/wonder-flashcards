package com.animalcards.app.audio

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.util.Locale
import java.util.UUID

enum class SpeechTag {
    NAME_ZH,
    NAME_EN,
    FUN_FACT
}

class AnimalSpeaker(context: Context) {

    var isReady by mutableStateOf(false)
        private set

    var isSpeaking by mutableStateOf(false)
        private set

    var activeTag by mutableStateOf<SpeechTag?>(null)
        private set

    var baseSpeechRate: Float = 0.88f

    private val mainHandler = Handler(Looper.getMainLooper())
    private var tts: TextToSpeech? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val engine = tts ?: return@TextToSpeech
                setPreferredLocale(engine, Locale.SIMPLIFIED_CHINESE)
                engine.setPitch(1.05f)
                engine.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        mainHandler.post { isSpeaking = true }
                    }

                    override fun onDone(utteranceId: String?) {
                        mainHandler.post {
                            isSpeaking = false
                            activeTag = null
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        mainHandler.post {
                            isSpeaking = false
                            activeTag = null
                        }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        mainHandler.post {
                            isSpeaking = false
                            activeTag = null
                        }
                    }
                })
                mainHandler.post { isReady = true }
            }
        }
    }

    private fun setPreferredLocale(engine: TextToSpeech, locale: Locale) {
        val result = engine.setLanguage(locale)
        if (result == TextToSpeech.LANG_MISSING_DATA ||
            result == TextToSpeech.LANG_NOT_SUPPORTED
        ) {
            if (locale == Locale.SIMPLIFIED_CHINESE) {
                engine.setLanguage(Locale.CHINESE)
            } else if (locale == Locale.US) {
                engine.setLanguage(Locale.ENGLISH)
            }
        }
    }

    fun speakChinese(text: String, tag: SpeechTag = SpeechTag.NAME_ZH) {
        val engine = tts ?: return
        if (!isReady) return
        setPreferredLocale(engine, Locale.SIMPLIFIED_CHINESE)
        val adjustedRate = if (tag == SpeechTag.FUN_FACT) {
            (baseSpeechRate * 1.04f).coerceIn(0.6f, 1.3f)
        } else {
            baseSpeechRate
        }
        engine.setSpeechRate(adjustedRate)
        activeTag = tag
        engine.speak(
            text,
            TextToSpeech.QUEUE_FLUSH,
            null,
            UUID.randomUUID().toString()
        )
    }

    fun speakEnglish(text: String) {
        val engine = tts ?: return
        if (!isReady) return
        setPreferredLocale(engine, Locale.US)
        engine.setSpeechRate((baseSpeechRate * 0.95f).coerceIn(0.6f, 1.25f))
        activeTag = SpeechTag.NAME_EN
        engine.speak(
            text,
            TextToSpeech.QUEUE_FLUSH,
            null,
            UUID.randomUUID().toString()
        )
    }

    fun stop() {
        tts?.stop()
        isSpeaking = false
        activeTag = null
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        isReady = false
        isSpeaking = false
        activeTag = null
    }
}
