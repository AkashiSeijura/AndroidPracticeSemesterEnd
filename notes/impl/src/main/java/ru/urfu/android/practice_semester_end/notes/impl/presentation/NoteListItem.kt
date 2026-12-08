package ru.urfu.android.practice_semester_end.notes.impl.presentation

import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.Note

@Composable
fun NoteListItem(
    note: Note,
    modifier: Modifier = Modifier,
) {
    ListItem(
        modifier = modifier,
        headlineContent = { Text(note.text) },
    )
}
