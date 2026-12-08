package ru.urfu.android.practice_semester_end.events.impl.domain.reminder

import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event

interface EventReminderScheduler {
    /** Планирует уведомление на время события. false, если время не разобрать или оно уже прошло. */
    fun schedule(event: Event): Boolean

    fun cancel(eventId: Long)

    fun isScheduled(eventId: Long): Boolean
}
