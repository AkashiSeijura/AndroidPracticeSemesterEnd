package ru.urfu.android.practice_semester_end.notes.impl.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val text: String,
    val photoPath: String? = null,
    /** id события с сервера; null — заметка ни к чему не привязана. */
    val eventId: Long? = null,
    /** Название события на момент привязки — чтобы показывать его без сети. */
    val eventTitle: String? = null,
)
