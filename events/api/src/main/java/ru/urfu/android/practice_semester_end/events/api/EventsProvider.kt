package ru.urfu.android.practice_semester_end.events.api

/** Публичный контракт модуля событий: позволяет другим модулям получить список событий. */
interface EventsProvider {
    suspend fun getEvents(): List<EventShort>
}
