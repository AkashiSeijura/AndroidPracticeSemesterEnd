package ru.urfu.android.practice_semester_end.events.impl.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event

@Composable
fun EventListItem(
    event: Event,
    modifier: Modifier = Modifier,
) {
    ListItem(
        modifier = modifier,
        headlineContent = { Text(event.title) },
        supportingContent = {
            Column {
                Text(event.details)
                EventNoteAction(event)
            }
        },
    )
}
