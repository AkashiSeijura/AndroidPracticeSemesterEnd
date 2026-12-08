package ru.urfu.android.practice_semester_end.notes.impl.presentation.navigation

import ru.urfu.android.practice_semester_end.core.navigation.Navigator
import ru.urfu.android.practice_semester_end.notes.api.NoteCreationLauncher

class NoteCreationLauncherImpl(
    private val navigator: Navigator,
) : NoteCreationLauncher {
    override fun openForEvent(eventId: Long, eventTitle: String) {
        val route = AddNoteForEventRoute(eventId, eventTitle)
        if (navigator.backStack.lastOrNull() != route) {
            navigator.goTo(route)
        }
    }
}
