package ru.urfu.android.practice_semester_end.events.impl.data.reminder

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event
import ru.urfu.android.practice_semester_end.events.impl.domain.model.startMillis
import ru.urfu.android.practice_semester_end.events.impl.domain.reminder.EventReminderScheduler

class AlarmEventReminderScheduler(
    private val context: Context,
) : EventReminderScheduler {

    private val alarmManager = context.getSystemService(AlarmManager::class.java)

    override fun schedule(event: Event): Boolean {
        val triggerAt = event.startMillis() ?: return false
        if (triggerAt <= System.currentTimeMillis()) return false

        val intent = Intent(context, EventReminderReceiver::class.java)
            .putExtra(EventReminderReceiver.EXTRA_EVENT_ID, event.id)
            .putExtra(EventReminderReceiver.EXTRA_TITLE, event.title)
            .putExtra(EventReminderReceiver.EXTRA_DETAILS, event.details)
        val pendingIntent = PendingIntent.getBroadcast(
            context,
            event.id.toInt(),
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
        )

        // На Android 12+ точные будильники могут быть запрещены пользователем, тогда ставим неточный.
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()) {
            alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pendingIntent)
        } else {
            alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, pendingIntent)
        }
        return true
    }

    override fun cancel(eventId: Long) {
        findPendingIntent(eventId)?.let {
            alarmManager.cancel(it)
            it.cancel()
        }
    }

    override fun isScheduled(eventId: Long): Boolean = findPendingIntent(eventId) != null

    private fun findPendingIntent(eventId: Long): PendingIntent? = PendingIntent.getBroadcast(
        context,
        eventId.toInt(),
        Intent(context, EventReminderReceiver::class.java),
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_NO_CREATE,
    )
}
