package ru.urfu.android.practice_semester_end.di

import org.koin.dsl.module
import ru.urfu.android.practice_semester_end.core.navigation.Navigator
import ru.urfu.android.practice_semester_end.events.impl.presentation.navigation.EventsRoute

val navigationModule = module {
    single { Navigator(EventsRoute) }
}
