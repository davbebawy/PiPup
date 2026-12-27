package nl.rogro82.pipup

import android.view.WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
import android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
import android.view.WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
import org.junit.Assert.assertEquals
import org.junit.Test

class WindowInputTest {
    @Test
    fun `a popup without buttons lets keys and touches through`() {
        assertEquals(FLAG_NOT_FOCUSABLE or FLAG_NOT_TOUCHABLE, inputFlags(hasButtons = false))
    }

    @Test
    fun `a popup with buttons takes focus and touches`() {
        assertEquals(FLAG_NOT_TOUCH_MODAL, inputFlags(hasButtons = true))
    }
}
