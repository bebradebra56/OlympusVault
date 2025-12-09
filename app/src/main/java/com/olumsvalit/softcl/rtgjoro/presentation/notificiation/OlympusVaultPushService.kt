package com.olumsvalit.softcl.rtgjoro.presentation.notificiation

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.os.bundleOf
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.olumsvalit.softcl.OlympusVaultActivity
import com.olumsvalit.softcl.R
import com.olumsvalit.softcl.rtgjoro.presentation.app.OlympusVaultApplication

private const val OLYMPUS_VAULT_CHANNEL_ID = "olympus_vault_notifications"
private const val OLYMPUS_VAULT_CHANNEL_NAME = "OlympusVault Notifications"
private const val OLYMPUS_VAULT_NOT_TAG = "OlympusVault"

class OlympusVaultPushService : FirebaseMessagingService(){
    override fun onNewToken(token: String) {
        super.onNewToken(token)
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)

        // Обработка notification payload
        remoteMessage.notification?.let {
            if (remoteMessage.data.contains("url")) {
                olympusVaultShowNotification(it.title ?: OLYMPUS_VAULT_NOT_TAG, it.body ?: "", data = remoteMessage.data["url"])
            } else {
                olympusVaultShowNotification(it.title ?: OLYMPUS_VAULT_NOT_TAG, it.body ?: "", data = null)
            }
        }

        // Обработка data payload
        if (remoteMessage.data.isNotEmpty()) {
            olympusVaultHandleDataPayload(remoteMessage.data)
        }
    }

    private fun olympusVaultShowNotification(title: String, message: String, data: String?) {
        val olympusVaultNotificationManager =
            getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        // Создаем канал уведомлений для Android 8+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                OLYMPUS_VAULT_CHANNEL_ID,
                OLYMPUS_VAULT_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            )
            olympusVaultNotificationManager.createNotificationChannel(channel)
        }

        val olympusVaultIntent = Intent(this, OlympusVaultActivity::class.java).apply {
            putExtras(bundleOf(
                "url" to data
            ))
            flags = Intent.FLAG_ACTIVITY_NEW_TASK
        }
        val olympusVaultPendingIntent = PendingIntent.getActivity(
            this,
            0,
            olympusVaultIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val olympusVaultNotification = NotificationCompat.Builder(this, OLYMPUS_VAULT_CHANNEL_ID)
            .setContentTitle(title)
            .setContentText(message)
            .setSmallIcon(R.drawable.olympus_vault_noti_icon)
            .setAutoCancel(true)
            .setContentIntent(olympusVaultPendingIntent)
            .build()

        olympusVaultNotificationManager.notify(System.currentTimeMillis().toInt(), olympusVaultNotification)
    }

    private fun olympusVaultHandleDataPayload(data: Map<String, String>) {
        data.forEach { (key, value) ->
            Log.d(OlympusVaultApplication.OLYMPUS_VAULT_MAIN_TAG, "Data key=$key value=$value")
        }
    }
}