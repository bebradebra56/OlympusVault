package com.olumsvalit.softcl

import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updateLayoutParams
import com.olumsvalit.softcl.rtgjoro.OlympusVaultGlobalLayoutUtil
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication
import com.olumsvalit.softcl.rtgjoro.presentation.pushhandler.OlympusVaultPushHandler
import com.olumsvalit.softcl.rtgjoro.olympusVaultSetupSystemBars
import org.koin.android.ext.android.inject

class OlympusVaultActivity : AppCompatActivity() {

    private val olympusVaultPushHandler by inject<OlympusVaultPushHandler>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        olympusVaultSetupSystemBars()
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContentView(R.layout.activity_olympus_vault)

        val olympusVaultRootView = findViewById<View>(android.R.id.content)
        OlympusVaultGlobalLayoutUtil().olympusVaultAssistActivity(this)
        ViewCompat.setOnApplyWindowInsetsListener(olympusVaultRootView) { olympusVaultView, olympusVaultInsets ->
            val olympusVaultSystemBars = olympusVaultInsets.getInsets(WindowInsetsCompat.Type.systemBars())
            val olympusVaultDisplayCutout = olympusVaultInsets.getInsets(WindowInsetsCompat.Type.displayCutout())
            val olympusVaultIme = olympusVaultInsets.getInsets(WindowInsetsCompat.Type.ime())


            val olympusVaultTopPadding = maxOf(olympusVaultSystemBars.top, olympusVaultDisplayCutout.top)
            val olympusVaultLeftPadding = maxOf(olympusVaultSystemBars.left, olympusVaultDisplayCutout.left)
            val olympusVaultRightPadding = maxOf(olympusVaultSystemBars.right, olympusVaultDisplayCutout.right)
            window.setSoftInputMode(OlympusVaultApplication.olympusVaultInputMode)

            if (window.attributes.softInputMode == WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN) {
                Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "ADJUST PUN")
                val olympusVaultBottomInset = maxOf(olympusVaultSystemBars.bottom, olympusVaultDisplayCutout.bottom)

                olympusVaultView.setPadding(olympusVaultLeftPadding, olympusVaultTopPadding, olympusVaultRightPadding, 0)

                olympusVaultView.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    bottomMargin = olympusVaultBottomInset
                }
            } else {
                Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "ADJUST RESIZE")

                val olympusVaultBottomInset = maxOf(olympusVaultSystemBars.bottom, olympusVaultDisplayCutout.bottom, olympusVaultIme.bottom)

                olympusVaultView.setPadding(olympusVaultLeftPadding, olympusVaultTopPadding, olympusVaultRightPadding, 0)

                olympusVaultView.updateLayoutParams<ViewGroup.MarginLayoutParams> {
                    bottomMargin = olympusVaultBottomInset
                }
            }



            WindowInsetsCompat.CONSUMED
        }
        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Activity onCreate()")
        olympusVaultPushHandler.olympusVaultHandlePush(intent.extras)
    }

    override fun onWindowFocusChanged(hasFocus: Boolean) {
        super.onWindowFocusChanged(hasFocus)
        if (hasFocus) {
            olympusVaultSetupSystemBars()
        }
    }

    override fun onResume() {
        super.onResume()
        olympusVaultSetupSystemBars()
    }
}