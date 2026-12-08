package ru.urfu.android.practice_semester_end.notes.impl.presentation.model

import ru.urfu.android.practice_semester_end.notes.impl.domain.model.Note

data class NotesListViewState(
    val notes: List<Note> = emptyList(),
)
