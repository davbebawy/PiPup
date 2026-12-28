package nl.rogro82.pipup

import android.view.WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
import android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
import android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WindowInputTest {
    private val button = PopupProps.Button("ok", "OK")

    @Test
    fun `a popup without buttons lets touches through`() {
        assertFalse(takesTouches(PopupProps(), sdk = 28))
    }

    @Test
    fun `a full-screen popup keeps its touches from Android 8`() {
        assertTrue(takesTouches(PopupProps(fullscreen = true), sdk = 28))
        assertFalse(takesTouches(PopupProps(fullscreen = true), sdk = 25))
    }

    @Test
    fun `touch overrides the default both ways`() {
        assertTrue(takesTouches(PopupProps(touch = true), sdk = 28))
        assertFalse(takesTouches(PopupProps(touch = false, fullscreen = true), sdk = 28))
    }

    @Test
    fun `a popup with buttons always takes touches`() {
        assertTrue(takesTouches(PopupProps(buttons = listOf(button), touch = false), sdk = 28))
    }

    @Test
    fun `changing touch redraws the popup`() {
        assertFalse(PopupProps(id = "a").sameContent(PopupProps(id = "a", touch = true)))
    }

    @Test
    fun `flags`() {
        assertEquals(FLAG_NOT_TOUCH_MODAL, inputFlags(hasButtons = true, passTouches = false))
        assertEquals(FLAG_NOT_FOCUSABLE or FLAG_NOT_TOUCHABLE, inputFlags(hasButtons = false, passTouches = true))
        assertEquals(FLAG_NOT_FOCUSABLE, inputFlags(hasButtons = false, passTouches = false))
    }

    @Test
    fun `touches pass up to Android 11, and later only on a touch screen`() {
        assertTrue(canPassTouches(sdk = 28, hasTouchscreen = true))
        assertTrue(canPassTouches(sdk = 30, hasTouchscreen = false))
        assertFalse(canPassTouches(sdk = 31, hasTouchscreen = false))
        assertTrue(canPassTouches(sdk = 34, hasTouchscreen = true))
    }
}
