package com.jarvis.assistant.media

import android.content.Context
import android.content.Intent
import android.media.AudioManager
import android.view.KeyEvent

enum class SpotifyAction(val keyCode: Int?) {
    OPEN(null),
    PLAY_PAUSE(KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE),
    NEXT(KeyEvent.KEYCODE_MEDIA_NEXT),
    PREVIOUS(KeyEvent.KEYCODE_MEDIA_PREVIOUS),
    STOP(KeyEvent.KEYCODE_MEDIA_STOP),
    VOLUME_UP(null),
    VOLUME_DOWN(null)
}

data class SpotifyControllerResult(
    val success: Boolean,
    val action: SpotifyAction,
    val message: String,
    val verified: Boolean,
    val evidence: Map<String, String> = emptyMap()
)

class SpotifyMediaController(private val context: Context) {
    private val audioManager = context.getSystemService(Context.AUDIO_SERVICE) as AudioManager

    fun execute(action: SpotifyAction): SpotifyControllerResult {
        if (action == SpotifyAction.OPEN) {
            val launch = context.packageManager.getLaunchIntentForPackage("com.spotify.music")
                ?: return SpotifyControllerResult(false, action, "Spotify is not installed.", false)
            launch.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            context.startActivity(launch)
            val verified = context.packageManager.getLaunchIntentForPackage("com.spotify.music") != null
            return SpotifyControllerResult(
                verified,
                action,
                if (verified) "Sent Spotify an open-app request." else "Could not verify that Spotify is installed.",
                verified,
                mapOf("package" to "com.spotify.music")
            )
        }

        val keyCode = action.keyCode
        if (keyCode != null) {
            val down = Intent(Intent.ACTION_MEDIA_BUTTON).apply {
                putExtra(Intent.EXTRA_KEY_EVENT, KeyEvent(KeyEvent.ACTION_DOWN, keyCode))
            }
            val up = Intent(Intent.ACTION_MEDIA_BUTTON).apply {
                putExtra(Intent.EXTRA_KEY_EVENT, KeyEvent(KeyEvent.ACTION_UP, keyCode))
            }
            context.sendOrderedBroadcast(down, null)
            context.sendOrderedBroadcast(up, null)
            return SpotifyControllerResult(
                true,
                action,
                "Sent the Android media-button request for ${action.name.lowercase()}.",
                false,
                mapOf("keycode" to keyCode.toString(), "verification" to "MediaSession state was not observable")
            )
        }

        val stream = AudioManager.STREAM_MUSIC
        val direction = if (action == SpotifyAction.VOLUME_UP) AudioManager.ADJUST_RAISE else AudioManager.ADJUST_LOWER
        val before = try { audioManager.getStreamVolume(stream) } catch (_: Exception) { -1 }
        audioManager.adjustStreamVolume(stream, direction, 0)
        val after = try { audioManager.getStreamVolume(stream) } catch (_: Exception) { -1 }
        val verified = try {
            before >= 0 && after >= 0 && before != after
        } catch (_: Exception) {
            false
        }
        return SpotifyControllerResult(
            verified,
            action,
            if (verified) "Sent a system music-volume change request." else "Could not verify the music volume.",
            verified,
            mapOf("volume" to audioManager.getStreamVolume(stream).toString())
        )
    }
}
