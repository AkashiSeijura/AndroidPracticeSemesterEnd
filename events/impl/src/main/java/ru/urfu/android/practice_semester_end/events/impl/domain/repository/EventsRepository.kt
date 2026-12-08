package ru.urfu.android.practice_semester_end.events.impl.domain.repository

import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event

interface EventsRepository {
    suspend fun getEvents(): List<Event>
}
