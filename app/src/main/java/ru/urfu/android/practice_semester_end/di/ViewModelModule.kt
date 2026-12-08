package ru.urfu.android.practice_semester_end.di

import org.koin.core.module.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import ru.urfu.android.practice_semester_end.events.impl.domain.usecase.GetEventsUseCase
import ru.urfu.android.practice_semester_end.events.impl.presentation.EventsViewModel
import ru.urfu.android.practice_semester_end.notes.impl.domain.model.NoteEvent
import ru.urfu.android.practice_semester_end.notes.impl.domain.usecase.AddNoteUseCase
import ru.urfu.android.practice_semester_end.notes.impl.domain.usecase.GetNoteEventsUseCase
import ru.urfu.android.practice_semester_end.notes.impl.domain.usecase.GetNotesUseCase
import ru.urfu.android.practice_semester_end.notes.impl.presentation.AddNoteViewModel
import ru.urfu.android.practice_semester_end.notes.impl.presentation.NotesViewModel
import ru.urfu.android.practice_semester_end.presentation.settings.SettingsViewModel

val viewModelModule = module {
    single { GetEventsUseCase(get()) }
    single { GetNotesUseCase(get()) }
    single { AddNoteUseCase(get()) }
    single { GetNoteEventsUseCase(get()) }
    viewModelOf(::EventsViewModel)
    viewModelOf(::NotesViewModel)
    viewModel { parameters ->
        AddNoteViewModel(get(), get(), get(), initialEvent = parameters.getOrNull<NoteEvent>())
    }
    viewModelOf(::SettingsViewModel)
}
