package ru.urfu.android.practice_semester_end.events.impl.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event
import ru.urfu.android.practice_semester_end.events.impl.domain.reminder.EventReminderScheduler
import ru.urfu.android.practice_semester_end.events.impl.domain.usecase.GetEventsUseCase

class EventsViewModel(
    private val getEvents: GetEventsUseCase,
    private val reminderScheduler: EventReminderScheduler,
) : ViewModel() {

    private val _events = MutableStateFlow<List<Event>>(emptyList())
    val events: StateFlow<List<Event>> = _events.asStateFlow()

    /** id событий, для которых уже запланировано уведомление. */
    private val _reminders = MutableStateFlow<Set<Long>>(emptySet())
    val reminders: StateFlow<Set<Long>> = _reminders.asStateFlow()

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            runCatching { getEvents() }
                .onSuccess { loaded ->
                    _events.value = loaded
                    _reminders.value = loaded
                        .filter { reminderScheduler.isScheduled(it.id) }
                        .map { it.id }
                        .toSet()
                }
        }
    }

    fun toggleReminder(event: Event) {
        if (event.id in _reminders.value) {
            reminderScheduler.cancel(event.id)
            _reminders.value -= event.id
        } else if (reminderScheduler.schedule(event)) {
            _reminders.value += event.id
        }
    }
}
