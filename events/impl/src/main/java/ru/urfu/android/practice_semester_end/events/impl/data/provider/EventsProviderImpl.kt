package ru.urfu.android.practice_semester_end.events.impl.data.provider

import ru.urfu.android.practice_semester_end.events.api.EventShort
import ru.urfu.android.practice_semester_end.events.api.EventsProvider
import ru.urfu.android.practice_semester_end.events.impl.domain.repository.EventsRepository

class EventsProviderImpl(
    private val repository: EventsRepository,
) : EventsProvider {

    override suspend fun getEvents(): List<EventShort> =
        repository.getEvents().map { EventShort(id = it.id, title = it.title) }
}
