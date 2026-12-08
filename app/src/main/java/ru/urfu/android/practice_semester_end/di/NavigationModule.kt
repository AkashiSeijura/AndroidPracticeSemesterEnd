package ru.urfu.android.practice_semester_end.di

import org.koin.dsl.module
import ru.urfu.android.practice_semester_end.core.navigation.Navigator
import ru.urfu.android.practice_semester_end.events.impl.presentation.navigation.EventsRoute
import ru.urfu.android.practice_semester_end.notes.api.NoteCreationLauncher
import ru.urfu.android.practice_semester_end.notes.impl.presentation.navigation.NoteCreationLauncherImpl

val navigationModule = module {
    single { Navigator(EventsRoute) }
    single<NoteCreationLauncher> { NoteCreationLauncherImpl(get()) }
}
