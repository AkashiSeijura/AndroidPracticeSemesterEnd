package ru.urfu.android.practice_semester_end.notes.impl.domain.usecase

import ru.urfu.android.practice_semester_end.events.api.EventsProvider
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.NoteEvent

/** События, к которым можно привязать заметку. Берутся через публичный контракт модуля событий. */
class GetNoteEventsUseCase(
    private val eventsProvider: EventsProvider,
) {
    suspend operator fun invoke(): List<NoteEvent> =
        eventsProvider.getEvents().map { NoteEvent(id = it.id, title = it.title) }
}
