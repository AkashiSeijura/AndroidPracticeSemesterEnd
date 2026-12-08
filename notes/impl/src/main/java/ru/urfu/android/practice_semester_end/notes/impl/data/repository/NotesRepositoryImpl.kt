package ru.urfu.android.practice_semester_end.notes.impl.data.repository

import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import ru.urfu.android.practice_semester_end.notes.api.NotesCleaner
import ru.urfu.android.practice_semester_end.notes.impl.data.local.NoteEntity
import ru.urfu.android.practice_semester_end.notes.impl.data.local.NotePhotoStorage
import ru.urfu.android.practice_semester_end.notes.impl.data.local.NotesDao
import ru.urfu.android.practice_semester_end.notes.impl.data.mapper.toNote
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.Note
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.NoteEvent
import ru.urfu.android.practice_semester_end.notes.impl.domain.repository.NotesRepository

class NotesRepositoryImpl(
    private val dao: NotesDao,
    private val photoStorage: NotePhotoStorage,
) : NotesRepository, NotesCleaner {

    private val writes = Mutex()

    override fun getNotes(): Flow<List<Note>> =
        dao.getAll().map { notes -> notes.map { it.toNote() } }

    override suspend fun addNote(text: String, photoUri: String?, event: NoteEvent?) = writes.withLock {
        val photoPath = photoUri?.let { photoStorage.save(it) }
        dao.insert(
            NoteEntity(
                text = text,
                photoPath = photoPath,
                eventId = event?.id,
                eventTitle = event?.title,
            )
        )
    }

    override suspend fun clearAll() = writes.withLock {
        withContext(NonCancellable) {
            dao.deleteAll()
            photoStorage.deleteAll()
        }
    }
}
