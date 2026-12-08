package ru.urfu.android.practice_semester_end.events.impl.data.api

import retrofit2.http.GET
import ru.urfu.android.practice_semester_end.events.impl.data.api.dto.EventDto

interface EventsApi {
    @GET("events")
    suspend fun getEvents(): List<EventDto>
}
