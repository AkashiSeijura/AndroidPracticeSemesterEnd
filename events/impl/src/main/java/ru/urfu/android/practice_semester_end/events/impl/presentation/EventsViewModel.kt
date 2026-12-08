package ru.urfu.android.practice_semester_end.events.impl.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.SerializationException
import retrofit2.HttpException
import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event
import ru.urfu.android.practice_semester_end.events.impl.domain.reminder.EventReminderScheduler
import ru.urfu.android.practice_semester_end.events.impl.domain.usecase.GetEventsUseCase
import ru.urfu.android.practice_semester_end.events.impl.presentation.model.EventsError
import ru.urfu.android.practice_semester_end.events.impl.presentation.model.EventsViewState
import java.io.IOException

class EventsViewModel(
    private val getEvents: GetEventsUseCase,
    private val reminderScheduler: EventReminderScheduler,
) : ViewModel() {

    private val mutableState = MutableStateFlow<EventsViewState>(EventsViewState.Loading)
    val viewState: StateFlow<EventsViewState> = mutableState.asStateFlow()

    /** id событий, для которых уже запланировано уведомление. */
    private val _reminders = MutableStateFlow<Set<Long>>(emptySet())
    val reminders: StateFlow<Set<Long>> = _reminders.asStateFlow()

    private var loadJob: Job? = null

    init {
        refresh()
    }

    /** Загрузка/перезагрузка списка: кнопка «Повторить» и pull-to-refresh. */
    fun refresh() {
        if (loadJob?.isActive == true) return
        mutableState.update { state ->
            when (state) {
                is EventsViewState.Content -> state.copy(isRefreshing = true, refreshError = null)
                else -> EventsViewState.Loading
            }
        }
        loadJob = viewModelScope.launch {
            val newState = try {
                val loaded = getEvents()
                _reminders.value = loaded
                    .filter { reminderScheduler.isScheduled(it.id) }
                    .map { it.id }
                    .toSet()
                EventsViewState.Content(loaded)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                val error = e.toEventsError()
                when (val current = mutableState.value) {
                    // Данные уже есть — оставляем их и сообщаем об ошибке.
                    is EventsViewState.Content ->
                        current.copy(isRefreshing = false, refreshError = error)
                    else -> EventsViewState.Error(error)
                }
            }
            mutableState.value = newState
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

    /** Сообщение об ошибке обновления показано — сбрасываем его. */
    fun onRefreshErrorShown() {
        mutableState.update { state ->
            if (state is EventsViewState.Content) state.copy(refreshError = null) else state
        }
    }

    private fun Throwable.toEventsError(): EventsError = when (this) {
        is IOException -> EventsError.NoConnection
        is HttpException, is SerializationException -> EventsError.Server
        else -> EventsError.Unknown
    }
}
