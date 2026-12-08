package ru.urfu.android.practice_semester_end.events.impl.data.reminder

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.app.Notification

class EventReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        val id = intent.getLongExtra(EXTRA_EVENT_ID, -1L)
        if (id == -1L) return
        val title = intent.getStringExtra(EXTRA_TITLE).orEmpty()
        val details = intent.getStringExtra(EXTRA_DETAILS).orEmpty()

        val manager = context.getSystemService(NotificationManager::class.java)
        // Повторное создание канала безопасно, поэтому отдельный код в Application не нужен.
        manager.createNotificationChannel(
            NotificationChannel(CHANNEL_ID, "Напоминания о событиях", NotificationManager.IMPORTANCE_HIGH)
        )

        val openApp = context.packageManager.getLaunchIntentForPackage(context.packageName)?.let {
            PendingIntent.getActivity(context, id.toInt(), it, PendingIntent.FLAG_IMMUTABLE)
        }

        val notification = Notification.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
            .setContentTitle(title)
            .setContentText(details)
            .setStyle(Notification.BigTextStyle().bigText(details))
            .setContentIntent(openApp)
            .setAutoCancel(true)
            .build()

        // На Android 13+ без разрешения POST_NOTIFICATIONS вызов просто ничего не покажет.
        manager.notify(id.toInt(), notification)
    }

    companion object {
        const val CHANNEL_ID = "event_reminders"
        const val EXTRA_EVENT_ID = "event_id"
        const val EXTRA_TITLE = "event_title"
        const val EXTRA_DETAILS = "event_details"
    }
}
