package com.olumsvalit.softcl.rtgjoro.presentation.pushhandler

import android.os.Bundle
import android.util.Log
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication

class OlympusVaultPushHandler {
    fun olympusVaultHandlePush(extras: Bundle?) {
        Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Extras from Push = ${extras?.keySet()}")
        if (extras != null) {
            val map = olympusVaultBundleToMap(extras)
            Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Map from Push = $map")
            map?.let {
                if (map.containsKey("url")) {
                    OlympusVaultApplication.OLYMPUS_VAULT_FB_LI = map["url"]
                    Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "UrlFromActivity = $map")
                }
            }
        } else {
            Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Push data no!")
        }
    }

    private fun olympusVaultBundleToMap(extras: Bundle): Map<String, String?>? {
        val map: MutableMap<String, String?> = HashMap()
        val ks = extras.keySet()
        val iterator: Iterator<String> = ks.iterator()
        while (iterator.hasNext()) {
            val key = iterator.next()
            map[key] = extras.getString(key)
        }
        return map
    }

}