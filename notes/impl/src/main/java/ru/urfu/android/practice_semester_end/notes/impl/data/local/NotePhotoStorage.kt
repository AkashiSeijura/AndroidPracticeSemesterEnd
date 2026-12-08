package ru.urfu.android.practice_semester_end.notes.impl.data.local

import android.content.Context
import android.net.Uri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.UUID

/**
 * Копирует выбранное из галереи фото во внутреннее хранилище приложения.
 * URI из Photo Picker временный, поэтому храним собственную копию файла —
 * она доступна и после перезапуска приложения.
 */
class NotePhotoStorage(
    private val context: Context,
) {
    private val photosDir: File
        get() = File(context.filesDir, PHOTOS_DIR)

    suspend fun save(sourceUri: String): String = withContext(Dispatchers.IO) {
        val directory = photosDir.apply { mkdirs() }
        val target = File(directory, "${UUID.randomUUID()}.jpg")
        val input = context.contentResolver.openInputStream(Uri.parse(sourceUri))
            ?: error("Cannot open $sourceUri")
        input.use { source ->
            target.outputStream().use { sink -> source.copyTo(sink) }
        }
        target.absolutePath
    }

    suspend fun deleteAll() = withContext(Dispatchers.IO) {
        check(photosDir.deleteRecursively()) { "Could not delete note photos" }
    }

    private companion object {
        const val PHOTOS_DIR = "note_photos"
    }
}
