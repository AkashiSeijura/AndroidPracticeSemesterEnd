package ru.urfu.android.practice_semester_end.notes.impl.presentation

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.Note
import java.io.File

@Composable
fun NoteListItem(
    note: Note,
    modifier: Modifier = Modifier,
) {
    ListItem(
        modifier = modifier,
        headlineContent = { Text(note.text) },
        supportingContent = note.event?.let { event ->
            {
                Text(
                    text = "Событие: ${event.title}",
                    color = MaterialTheme.colorScheme.primary,
                )
            }
        },
        leadingContent = note.photoPath?.let { path ->
            {
                AsyncImage(
                    model = File(path),
                    contentDescription = "Фото заметки",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(72.dp)
                        .clip(RoundedCornerShape(8.dp)),
                )
            }
        },
    )
}
