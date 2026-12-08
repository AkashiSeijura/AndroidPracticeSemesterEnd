package ru.urfu.android.practice_semester_end.notes.impl.presentation.model

import ru.urfu.android.practice_semester_end.notes.impl.domain.model.NoteEvent

data class AddNoteViewState(
    val text: String = "",
    val photoUri: String? = null,
    val events: EventsState = EventsState.Loading,
    /** Выбранное событие; null — заметка без события. */
    val selectedEvent: NoteEvent? = null,
    val isSaving: Boolean = false,
) {
    val canSave: Boolean
        get() = !isSaving && (text.isNotBlank() || photoUri != null)
}

sealed interface EventsState {
    data object Loading : EventsState
    data object Error : EventsState
    data class Loaded(val events: List<NoteEvent>) : EventsState
}
