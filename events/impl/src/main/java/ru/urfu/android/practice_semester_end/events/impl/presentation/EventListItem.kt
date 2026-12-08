package ru.urfu.android.practice_semester_end.events.impl.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event
import ru.urfu.android.practice_semester_end.events.impl.domain.model.isUpcoming
import ru.urfu.android.practice_semester_end.events.impl.domain.model.startDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

private val timeFormatter = DateTimeFormatter.ofPattern("d MMMM, HH:mm", Locale("ru"))

@Composable
fun EventListItem(
    event: Event,
    hasReminder: Boolean,
    onReminderClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ListItem(
        modifier = modifier,
        overlineContent = {
            Text(event.startDateTime()?.format(timeFormatter) ?: event.time)
        },
        headlineContent = { Text(event.title) },
        supportingContent = {
            Column {
                Text(event.details)
                EventNoteAction(event)
            }
        },
        trailingContent = {
            IconButton(onClick = onReminderClick, enabled = event.isUpcoming()) {
                Icon(
                    imageVector = Icons.Default.Notifications,
                    contentDescription = if (hasReminder) "Отменить напоминание" else "Напомнить о событии",
                    tint = if (hasReminder) MaterialTheme.colorScheme.primary
                    else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        },
    )
}
