package com.jarvis.assistant.media

import org.junit.Assert.assertEquals
import org.junit.Test

class SpotifyMediaControllerPolicyTest {
    @Test
    fun supportedActionsMapToAndroidMediaKeys() {
        assertEquals(null, SpotifyAction.OPEN.keyCode)
        assertEquals(android.view.KeyEvent.KEYCODE_MEDIA_PLAY_PAUSE, SpotifyAction.PLAY_PAUSE.keyCode)
        assertEquals(android.view.KeyEvent.KEYCODE_MEDIA_NEXT, SpotifyAction.NEXT.keyCode)
        assertEquals(android.view.KeyEvent.KEYCODE_MEDIA_PREVIOUS, SpotifyAction.PREVIOUS.keyCode)
        assertEquals(android.view.KeyEvent.KEYCODE_MEDIA_STOP, SpotifyAction.STOP.keyCode)
    }

    @Test
    fun volumeActionsDoNotHavePlaybackKeyCodes() {
        assertEquals(null, SpotifyAction.VOLUME_UP.keyCode)
        assertEquals(null, SpotifyAction.VOLUME_DOWN.keyCode)
    }
}
