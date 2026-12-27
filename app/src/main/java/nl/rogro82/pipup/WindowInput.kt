package nl.rogro82.pipup

import android.os.Build
import android.view.WindowManager

/// Whether a popup without buttons is made untouchable, so a touch inside its window (transparent
/// parts too) reaches the app behind it. FLAG_NOT_FOCUSABLE alone only lets keys through.
///
/// Up to Android 11 that costs nothing. Since Android 12 the system only passes a touch through
/// another app's overlay when the window is see-through enough, and Android 13+ cuts the alpha of
/// such a window itself. So there it is done only on a device with a touch screen (see
/// [WindowManager.LayoutParams.alpha] in windowParams); a TV keeps its popups solid.
internal fun passesTouches(sdk: Int, hasTouchscreen: Boolean): Boolean =
    sdk < Build.VERSION_CODES.S || hasTouchscreen

/// Window flags that decide what input a popup takes. With buttons it takes focus and the touches
/// inside its own bounds; without buttons it takes no keys and, with [passTouches], no touches.
internal fun inputFlags(hasButtons: Boolean, passTouches: Boolean): Int = when {
    hasButtons -> WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
    passTouches -> WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
        WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
    else -> WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
}
