package ru.urfu.android.practice_semester_end.events.impl.data.repository

import ru.urfu.android.practice_semester_end.events.impl.data.api.EventsApi
import ru.urfu.android.practice_semester_end.events.impl.data.mapper.toEvent
import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event
import ru.urfu.android.practice_semester_end.events.impl.domain.repository.EventsRepository

class EventsRepositoryImpl(
    private val api: EventsApi,
) : EventsRepository {

    override suspend fun getEvents(): List<Event> =
        api.getEvents().map { it.toEvent() }
}
