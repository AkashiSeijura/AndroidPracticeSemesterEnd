package ru.urfu.android.practice_semester_end.events.impl.domain.usecase

import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event
import ru.urfu.android.practice_semester_end.events.impl.domain.repository.EventsRepository

class GetEventsUseCase(
    private val repository: EventsRepository,
) {
    suspend operator fun invoke(): List<Event> = repository.getEvents()
}
