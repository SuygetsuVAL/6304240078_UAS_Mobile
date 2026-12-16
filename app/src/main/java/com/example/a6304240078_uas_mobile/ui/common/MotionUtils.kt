package com.example.a6304240078_uas_mobile.ui.common

import android.content.Context
import android.provider.Settings
import android.view.MotionEvent
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.view.animation.OvershootInterpolator

object MotionUtils {

    private val decelerate = DecelerateInterpolator(1.8f)
    private val springBack = OvershootInterpolator(1.2f)

    fun isReducedMotion(context: Context): Boolean {
        val scale = try {
            Settings.Global.getFloat(
                context.contentResolver,
                Settings.Global.ANIMATOR_DURATION_SCALE,
                1f
            )
        } catch (_: Exception) {
            1f
        }
        return scale == 0f
    }

    fun animateStaggeredEntrance(view: View, position: Int) {
        if (isReducedMotion(view.context)) {
            view.alpha = 1f
            view.translationY = 0f
            view.scaleX = 1f
            view.scaleY = 1f
            return
        }

        val delay = (position.coerceAtMost(6) * 70L)
        view.animate().cancel()
        view.alpha = 0f
        view.translationY = 36f
        view.scaleX = 0.96f
        view.scaleY = 0.96f

        view.animate()
            .alpha(1f)
            .translationY(0f)
            .scaleX(1f)
            .scaleY(1f)
            .setStartDelay(delay)
            .setDuration(360L)
            .setInterpolator(decelerate)
            .start()
    }

    fun attachPressFeedback(view: View) {
        view.setOnTouchListener { v, event ->
            if (!isReducedMotion(v.context)) {
                when (event.actionMasked) {
                    MotionEvent.ACTION_DOWN -> {
                        v.animate().cancel()
                        v.animate()
                            .scaleX(0.98f)
                            .scaleY(0.98f)
                            .setDuration(90L)
                            .setInterpolator(decelerate)
                            .start()
                    }
                    MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                        v.animate().cancel()
                        v.animate()
                            .scaleX(1f)
                            .scaleY(1f)
                            .setDuration(180L)
                            .setInterpolator(springBack)
                            .start()
                    }
                }
            }
            false
        }
    }
}
