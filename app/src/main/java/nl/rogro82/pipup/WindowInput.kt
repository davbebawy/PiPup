package nl.rogro82.pipup

import android.view.WindowManager

/// Window flags that decide what input a popup takes.
///
/// With buttons it takes focus and touches inside its own bounds; touches beside it go to the
/// app behind. Without buttons it must take nothing: FLAG_NOT_FOCUSABLE lets keys through, but a
/// touch inside the window (transparent parts too) is still swallowed on every Android version
/// unless FLAG_NOT_TOUCHABLE is set as well.
internal fun inputFlags(hasButtons: Boolean): Int =
    if (hasButtons) WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL
    else WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or
        WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE
