package com.jarvis.assistant.ui.common

import android.content.res.ColorStateList
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.util.TypedValue
import androidx.core.content.ContextCompat
import androidx.core.graphics.ColorUtils
import com.google.android.material.button.MaterialButton
import com.jarvis.assistant.R

object HopeButtonStyler {
    enum class Variant {
        PRIMARY,
        OUTLINED,
        TEXT,
        DESTRUCTIVE
    }

    fun apply(button: MaterialButton, variant: Variant = Variant.PRIMARY) {
        val context = button.context
        val density = context.resources.displayMetrics.density
        fun dp(value: Int) = (value * density).toInt()
        val accent = resolveColor(context, R.attr.themeAccent, Color.rgb(47, 107, 255))
        val primaryFill = ColorUtils.blendARGB(accent, Color.BLACK, 0.2f)
        val border = resolveColor(context, R.attr.themeCardBorder, Color.LTGRAY)
        val foreground = when (variant) {
            Variant.PRIMARY -> Color.WHITE
            Variant.OUTLINED, Variant.TEXT -> accent
            Variant.DESTRUCTIVE -> Color.WHITE
        }

        button.isAllCaps = false
        button.textSize = 14f
        button.setTypeface(button.typeface, Typeface.BOLD)
        button.minimumHeight = dp(52)
        button.insetTop = 0
        button.insetBottom = 0
        button.cornerRadius = dp(14)
        button.setPaddingRelative(
            dp(18),
            dp(10),
            dp(18),
            dp(10)
        )
        button.setTextColor(foreground)
        button.rippleColor = ColorStateList.valueOf(
            ColorUtils.setAlphaComponent(
                if (variant == Variant.PRIMARY || variant == Variant.DESTRUCTIVE) Color.WHITE else accent,
                40
            )
        )

        when (variant) {
            Variant.PRIMARY -> {
                button.backgroundTintList = ColorStateList.valueOf(primaryFill)
                button.setStrokeColor(ColorStateList.valueOf(primaryFill))
                button.strokeWidth = 0
                button.elevation = context.resources.displayMetrics.density * 2
            }
            Variant.OUTLINED -> {
                button.backgroundTintList = ColorStateList.valueOf(Color.TRANSPARENT)
                button.setStrokeColor(ColorStateList.valueOf(border))
                button.strokeWidth = dp(1)
                button.elevation = 0f
            }
            Variant.TEXT -> {
                button.backgroundTintList = ColorStateList.valueOf(Color.TRANSPARENT)
                button.setStrokeColor(ColorStateList.valueOf(Color.TRANSPARENT))
                button.strokeWidth = 0
                button.elevation = 0f
            }
            Variant.DESTRUCTIVE -> {
                val destructive = Color.rgb(180, 35, 24)
                button.backgroundTintList = ColorStateList.valueOf(destructive)
                button.setStrokeColor(ColorStateList.valueOf(destructive))
                button.strokeWidth = 0
                button.elevation = context.resources.displayMetrics.density * 2
            }
        }
    }

    private fun resolveColor(context: Context, attribute: Int, fallback: Int): Int {
        val value = TypedValue()
        if (!context.theme.resolveAttribute(attribute, value, true)) return fallback
        return if (value.resourceId != 0) {
            ContextCompat.getColor(context, value.resourceId)
        } else {
            value.data
        }
    }
}
