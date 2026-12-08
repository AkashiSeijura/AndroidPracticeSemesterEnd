package ru.urfu.android.practice_semester_end.notes.impl.domain.model

data class Note(
    val id: Long,
    val text: String,
    val photoPath: String? = null,
    val event: NoteEvent? = null,
)

/** Событие, к которому относится заметка. */
data class NoteEvent(
    val id: Long,
    val title: String,
)
