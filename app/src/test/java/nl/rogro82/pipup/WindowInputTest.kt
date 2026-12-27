package nl.rogro82.pipup

import android.view.WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
import android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
import android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WindowInputTest {
    @Test
    fun `a popup without buttons lets keys and touches through`() {
        assertEquals(FLAG_NOT_FOCUSABLE or FLAG_NOT_TOUCHABLE, inputFlags(hasButtons = false, passTouches = true))
    }

    @Test
    fun `where touches cannot pass a popup without buttons still lets keys through`() {
        assertEquals(FLAG_NOT_FOCUSABLE, inputFlags(hasButtons = false, passTouches = false))
    }

    @Test
    fun `a popup with buttons takes focus and touches`() {
        assertEquals(FLAG_NOT_TOUCH_MODAL, inputFlags(hasButtons = true, passTouches = true))
        assertEquals(FLAG_NOT_TOUCH_MODAL, inputFlags(hasButtons = true, passTouches = false))
    }

    @Test
    fun `touches pass up to Android 11, and later only on a touch screen`() {
        assertTrue(passesTouches(sdk = 28, hasTouchscreen = true))
        assertTrue(passesTouches(sdk = 30, hasTouchscreen = false))
        assertFalse(passesTouches(sdk = 31, hasTouchscreen = false))
        assertTrue(passesTouches(sdk = 34, hasTouchscreen = true))
    }
}
