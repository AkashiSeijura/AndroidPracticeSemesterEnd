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
        get() = File(context.filesDir, PHOTOS_DIR).apply { mkdirs() }

    suspend fun save(sourceUri: String): String = withContext(Dispatchers.IO) {
        val target = File(photosDir, "${UUID.randomUUID()}.jpg")
        val input = context.contentResolver.openInputStream(Uri.parse(sourceUri))
            ?: error("Cannot open $sourceUri")
        input.use { source ->
            target.outputStream().use { sink -> source.copyTo(sink) }
        }
        target.absolutePath
    }

    private companion object {
        const val PHOTOS_DIR = "note_photos"
    }
}
