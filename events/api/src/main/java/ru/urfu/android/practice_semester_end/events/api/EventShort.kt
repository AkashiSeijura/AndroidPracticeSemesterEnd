package ru.urfu.android.practice_semester_end.events.api

/** Краткая информация о событии для других модулей (например, для привязки заметки). */
data class EventShort(
    val id: Long,
    val title: String,
)
