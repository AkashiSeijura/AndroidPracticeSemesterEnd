package ru.urfu.android.practice_semester_end.events.impl.presentation.model

import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event

/** Состояние экрана событий. */
sealed interface EventsViewState {

    /** Первая загрузка, данных ещё нет. */
    data object Loading : EventsViewState

    /** Загрузить не удалось, показать нечего. */
    data class Error(val error: EventsError) : EventsViewState

    /**
     * Список загружен.
     * [isRefreshing] — идёт повторная загрузка (pull-to-refresh),
     * [refreshError] — повторная загрузка упала, но старые данные остаются на экране.
     */
    data class Content(
        val events: List<Event>,
        val isRefreshing: Boolean = false,
        val refreshError: EventsError? = null,
    ) : EventsViewState
}

/** Причина ошибки, понятная пользователю. */
enum class EventsError(val title: String, val message: String) {
    NoConnection(
        title = "Сервер недоступен",
        message = "Не удалось подключиться к серверу. Проверьте, что сервер запущен и есть сеть.",
    ),
    Server(
        title = "Ошибка сервера",
        message = "Сервер ответил ошибкой. Попробуйте позже.",
    ),
    Unknown(
        title = "Что-то пошло не так",
        message = "Не удалось загрузить события.",
    ),
}
