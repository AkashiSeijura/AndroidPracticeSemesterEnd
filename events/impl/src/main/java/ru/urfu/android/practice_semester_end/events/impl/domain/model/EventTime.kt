package ru.urfu.android.practice_semester_end.events.impl.domain.model

import java.time.LocalDateTime
import java.time.ZoneId

fun Event.startDateTime(): LocalDateTime? =
    runCatching { LocalDateTime.parse(time) }.getOrNull()

fun Event.startMillis(): Long? =
    startDateTime()?.atZone(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()

fun Event.isUpcoming(nowMillis: Long = System.currentTimeMillis()): Boolean =
    startMillis()?.let { it > nowMillis } ?: false
