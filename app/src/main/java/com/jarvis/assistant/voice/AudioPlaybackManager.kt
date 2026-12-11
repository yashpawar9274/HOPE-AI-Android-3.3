package com.jarvis.assistant.voice

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFocusRequest
import android.media.AudioFormat
import android.media.AudioManager
import android.media.AudioTrack
import android.os.Build
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.withContext
import kotlinx.coroutines.Dispatchers
import java.util.concurrent.atomic.AtomicReference

class AudioPlaybackManager(context: Context) {
    private val appContext = context.applicationContext
    private val audioManager = appContext.getSystemService(Context.AUDIO_SERVICE) as AudioManager
    private val activeTrack = AtomicReference<AudioTrack?>()

    suspend fun play(pcm: ByteArray) = withContext(Dispatchers.IO) {
        require(pcm.isNotEmpty() && pcm.size % 2 == 0) { "Audio data is not aligned 16-bit PCM." }
        val minBuffer = AudioTrack.getMinBufferSize(
            SAMPLE_RATE,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        )
        check(minBuffer > 0) { "Android could not allocate an audio output buffer." }
        val focusListener = AudioManager.OnAudioFocusChangeListener { change ->
            activeTrack.get()?.let { track ->
                when (change) {
                    AudioManager.AUDIOFOCUS_LOSS -> stop()
                    AudioManager.AUDIOFOCUS_LOSS_TRANSIENT -> track.pause()
                    AudioManager.AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK -> track.setVolume(DUCK_VOLUME)
                    AudioManager.AUDIOFOCUS_GAIN -> {
                        track.setVolume(FULL_VOLUME)
                        if (track.state == AudioTrack.STATE_INITIALIZED &&
                            track.playState != AudioTrack.PLAYSTATE_PLAYING
                        ) {
                            track.play()
                        }
                    }
                }
            }
        }
        val focusRequest = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            AudioFocusRequest.Builder(AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK)
                .setAudioAttributes(audioAttributes())
                .setOnAudioFocusChangeListener(focusListener)
                .build()
        } else null
        val focusGranted = if (focusRequest != null) {
            audioManager.requestAudioFocus(focusRequest) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
        } else {
            @Suppress("DEPRECATION")
            audioManager.requestAudioFocus(
                focusListener,
                AudioManager.STREAM_MUSIC,
                AudioManager.AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK
            ) == AudioManager.AUDIOFOCUS_REQUEST_GRANTED
        }
        check(focusGranted) { "Android audio focus is unavailable." }
        var track: AudioTrack? = null
        try {
            track = AudioTrack.Builder()
                .setAudioAttributes(audioAttributes())
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setSampleRate(SAMPLE_RATE)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .build()
                )
                .setBufferSizeInBytes(maxOf(minBuffer * 2, 16_384))
                .setTransferMode(AudioTrack.MODE_STREAM)
                .build()
            check(track.state == AudioTrack.STATE_INITIALIZED) {
                "Android could not initialize audio playback."
            }
            activeTrack.set(track)
            track.play()
            var offset = 0
            while (offset < pcm.size) {
                currentCoroutineContext().ensureActive()
                val count = minOf(8_192, pcm.size - offset)
                val written = track.write(pcm, offset, count, AudioTrack.WRITE_BLOCKING)
                check(written > 0) { "Android audio playback stopped unexpectedly ($written)." }
                offset += written
            }
            val expectedFrames = pcm.size / BYTES_PER_SAMPLE
            val deadline = android.os.SystemClock.elapsedRealtime() +
                pcm.size * 1000L / (SAMPLE_RATE * BYTES_PER_SAMPLE) + PLAYBACK_TIMEOUT_MS
            while (track.playbackHeadPosition.toLong() < expectedFrames) {
                currentCoroutineContext().ensureActive()
                check(android.os.SystemClock.elapsedRealtime() < deadline) {
                    "Android audio playback did not reach completion."
                }
                kotlinx.coroutines.delay(10)
            }
        } finally {
            activeTrack.compareAndSet(track, null)
            track?.runCatching {
                if (state == AudioTrack.STATE_INITIALIZED) {
                    pause()
                    flush()
                    stop()
                }
                release()
            }
            if (focusRequest != null) {
                audioManager.abandonAudioFocusRequest(focusRequest)
            } else {
                @Suppress("DEPRECATION")
                audioManager.abandonAudioFocus(focusListener)
            }
        }
    }

    fun stop() {
        activeTrack.get()?.runCatching {
            if (state == AudioTrack.STATE_INITIALIZED) {
                pause()
                flush()
                stop()
            }
        }
    }

    private fun audioAttributes(): AudioAttributes =
        AudioAttributes.Builder()
            .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
            .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
            .build()

    private companion object {
        const val SAMPLE_RATE = 24000
        const val BYTES_PER_SAMPLE = 2
        const val PLAYBACK_TIMEOUT_MS = 5000L
        const val DUCK_VOLUME = 0.2f
        const val FULL_VOLUME = 1f
    }
}
