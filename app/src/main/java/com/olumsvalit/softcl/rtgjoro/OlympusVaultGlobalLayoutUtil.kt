package com.olumsvalit.softcl.rtgjoro

import android.app.Activity
import android.graphics.Rect
import android.view.View
import android.widget.FrameLayout
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication

class OlympusVaultGlobalLayoutUtil {

    private var olympusVaultMChildOfContent: View? = null
    private var olympusVaultUsableHeightPrevious = 0

    fun olympusVaultAssistActivity(activity: Activity) {
        val content = activity.findViewById<FrameLayout>(android.R.id.content)
        olympusVaultMChildOfContent = content.getChildAt(0)

        olympusVaultMChildOfContent?.viewTreeObserver?.addOnGlobalLayoutListener {
            possiblyResizeChildOfContent(activity)
        }
    }

    private fun possiblyResizeChildOfContent(activity: Activity) {
        val olympusVaultUsableHeightNow = olympusVaultComputeUsableHeight()
        if (olympusVaultUsableHeightNow != olympusVaultUsableHeightPrevious) {
            val olympusVaultUsableHeightSansKeyboard = olympusVaultMChildOfContent?.rootView?.height ?: 0
            val olympusVaultHeightDifference = olympusVaultUsableHeightSansKeyboard - olympusVaultUsableHeightNow

            if (olympusVaultHeightDifference > (olympusVaultUsableHeightSansKeyboard / 4)) {
                activity.window.setSoftInputMode(OlympusVaultApplication.olympusVaultInputMode)
            } else {
                activity.window.setSoftInputMode(OlympusVaultApplication.olympusVaultInputMode)
            }
//            mChildOfContent?.requestLayout()
            olympusVaultUsableHeightPrevious = olympusVaultUsableHeightNow
        }
    }

    private fun olympusVaultComputeUsableHeight(): Int {
        val r = Rect()
        olympusVaultMChildOfContent?.getWindowVisibleDisplayFrame(r)
        return r.bottom - r.top  // Visible height без status bar
    }
}