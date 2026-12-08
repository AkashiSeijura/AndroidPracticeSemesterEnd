package ru.urfu.android.practice_semester_end.notes.impl.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import ru.urfu.android.practice_semester_end.core.navigation.Navigator
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.NoteEvent
import ru.urfu.android.practice_semester_end.notes.impl.domain.usecase.AddNoteUseCase
import ru.urfu.android.practice_semester_end.notes.impl.domain.usecase.GetNoteEventsUseCase
import ru.urfu.android.practice_semester_end.notes.impl.presentation.model.AddNoteViewState
import ru.urfu.android.practice_semester_end.notes.impl.presentation.model.EventsState

class AddNoteViewModel(
    private val navigator: Navigator,
    private val addNote: AddNoteUseCase,
    private val getNoteEvents: GetNoteEventsUseCase,
    initialEvent: NoteEvent? = null,
) : ViewModel() {

    private val mutableState = MutableStateFlow(AddNoteViewState(selectedEvent = initialEvent))
    val viewState = mutableState.asStateFlow()

    init {
        loadEvents()
    }

    fun loadEvents() {
        mutableState.update { it.copy(events = EventsState.Loading) }
        viewModelScope.launch {
            val events = try {
                EventsState.Loaded(getNoteEvents())
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                EventsState.Error
            }
            mutableState.update { it.copy(events = events) }
        }
    }

    fun onTextChange(text: String) {
        mutableState.update { it.copy(text = text) }
    }

    fun onPhotoPicked(uri: String?) {
        if (uri != null) mutableState.update { it.copy(photoUri = uri) }
    }

    fun onPhotoRemoved() {
        mutableState.update { it.copy(photoUri = null) }
    }

    fun onEventSelected(event: NoteEvent?) {
        mutableState.update { it.copy(selectedEvent = event) }
    }

    fun onBack() {
        navigator.goBack()
    }

    fun onSaveClicked() {
        val state = viewState.value
        if (!state.canSave) return
        mutableState.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            addNote(state.text, state.photoUri, state.selectedEvent)
            navigator.goBack()
        }
    }
}
