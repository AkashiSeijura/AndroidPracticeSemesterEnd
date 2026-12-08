package ru.urfu.android.practice_semester_end.notes.impl.presentation

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.urfu.android.practice_semester_end.notes.impl.presentation.model.AddNoteViewState

@Composable
fun AddNoteDialog(
    viewModel: AddNoteViewModel = koinViewModel(),
) {
    val state by viewModel.viewState.collectAsStateWithLifecycle()

    AddNoteDialog(
        state = state,
        onTextChange = viewModel::onTextChange,
        onSaveClick = viewModel::onSaveClicked,
        onDismiss = viewModel::onBack,
    )
}

@Composable
fun AddNoteDialog(
    state: AddNoteViewState,
    onTextChange: (String) -> Unit = {},
    onSaveClick: () -> Unit = {},
    onDismiss: () -> Unit = {},
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Новая заметка") },
        text = {
            OutlinedTextField(
                value = state.text,
                onValueChange = onTextChange,
                modifier = Modifier.fillMaxWidth(),
                placeholder = { Text("Текст заметки") },
            )
        },
        confirmButton = {
            TextButton(
                onClick = onSaveClick,
                enabled = state.text.isNotBlank(),
            ) {
                Text("Сохранить")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Отмена")
            }
        },
    )
}

@Preview(showBackground = true)
@Composable
private fun AddNoteDialogPreview() {
    MaterialTheme {
        AddNoteDialog(state = AddNoteViewState("Пример текста"))
    }
}
