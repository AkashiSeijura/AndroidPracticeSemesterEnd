package ru.urfu.android.practice_semester_end.notes.impl.presentation.navigation

import ru.urfu.android.practice_semester_end.core.navigation.Route

data object NotesRoute : Route

data object AddNoteRoute : Route

data class AddNoteForEventRoute(val eventId: Long, val eventTitle: String) : Route
