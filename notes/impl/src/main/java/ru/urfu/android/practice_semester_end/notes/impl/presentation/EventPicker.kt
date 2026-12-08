package ru.urfu.android.practice_semester_end.notes.impl.presentation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.NoteEvent
import ru.urfu.android.practice_semester_end.notes.impl.presentation.model.EventsState

private const val NO_EVENT = "Без события"

/** Необязательный выбор события, к которому относится заметка. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EventPicker(
    events: EventsState,
    selected: NoteEvent?,
    onSelect: (NoteEvent?) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var expanded by remember { mutableStateOf(false) }
    val available = (events as? EventsState.Loaded)?.events.orEmpty()

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = it && events is EventsState.Loaded },
        modifier = modifier,
    ) {
        OutlinedTextField(
            value = selected?.title ?: NO_EVENT,
            onValueChange = {},
            readOnly = true,
            singleLine = true,
            label = { Text("Событие") },
            supportingText = when (events) {
                EventsState.Loading -> ({ Text("Загружаем события…") })
                EventsState.Error -> ({ Text("Не удалось загрузить события") })
                is EventsState.Loaded ->
                    if (available.isEmpty()) ({ Text("Событий нет") }) else null
            },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable),
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
        ) {
            DropdownMenuItem(
                text = { Text(NO_EVENT, style = MaterialTheme.typography.bodyLarge) },
                onClick = {
                    onSelect(null)
                    expanded = false
                },
            )
            available.forEach { event ->
                DropdownMenuItem(
                    text = { Text(event.title) },
                    onClick = {
                        onSelect(event)
                        expanded = false
                    },
                )
            }
        }
    }
    if (events is EventsState.Error) {
        TextButton(onClick = onRetry) { Text("Повторить") }
    }
}
