package ru.urfu.android.practice_semester_end.presentation.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import ru.urfu.android.practice_semester_end.R
import ru.urfu.android.practice_semester_end.notes.api.NotesCleaner

class SettingsViewModel(
    private val notesCleaner: NotesCleaner,
) : ViewModel() {

    private val deleting = MutableStateFlow(false)
    val isDeleting = deleting.asStateFlow()

    private val messages = Channel<Int>(Channel.CONFLATED)
    val deletionMessages = messages.receiveAsFlow()

    fun onDeleteAllConfirmed() {
        if (!deleting.compareAndSet(expect = false, update = true)) return

        viewModelScope.launch {
            try {
                notesCleaner.clearAll()
                messages.trySend(R.string.settings_notes_deleted)
            } catch (error: CancellationException) {
                throw error
            } catch (_: Exception) {
                messages.trySend(R.string.settings_delete_failed)
            } finally {
                deleting.value = false
            }
        }
    }
}
