package ru.urfu.android.practice_semester_end.events.impl.presentation

import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import org.koin.compose.koinInject
import ru.urfu.android.practice_semester_end.events.impl.R
import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event
import ru.urfu.android.practice_semester_end.notes.api.NoteCreationLauncher

@Composable
internal fun EventNoteAction(event: Event) {
    val launcher = if (LocalInspectionMode.current) null else koinInject<NoteCreationLauncher>()

    TextButton(onClick = { launcher?.openForEvent(event.id, event.title) }) {
        Text(stringResource(R.string.event_add_note))
    }
}
