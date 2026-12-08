package ru.urfu.android.practice_semester_end.notes.impl.domain.usecase

import kotlinx.coroutines.flow.Flow
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.Note
import ru.urfu.android.practice_semester_end.notes.impl.domain.repository.NotesRepository

class GetNotesUseCase(
    private val repository: NotesRepository,
) {
    operator fun invoke(): Flow<List<Note>> = repository.getNotes()
}
