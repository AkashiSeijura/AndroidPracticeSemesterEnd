package ru.urfu.android.practice_semester_end.notes.impl.data.mapper

import ru.urfu.android.practice_semester_end.notes.impl.data.local.NoteEntity
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.Note
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.NoteEvent

fun NoteEntity.toNote(): Note = Note(
    id = id,
    text = text,
    photoPath = photoPath,
    event = eventId?.let { NoteEvent(id = it, title = eventTitle.orEmpty()) },
)
