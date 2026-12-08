package ru.urfu.android.practice_semester_end.di

import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module
import ru.urfu.android.practice_semester_end.events.api.EventsProvider
import ru.urfu.android.practice_semester_end.events.impl.data.provider.EventsProviderImpl
import ru.urfu.android.practice_semester_end.events.impl.data.reminder.AlarmEventReminderScheduler
import ru.urfu.android.practice_semester_end.events.impl.data.repository.EventsRepositoryImpl
import ru.urfu.android.practice_semester_end.events.impl.domain.reminder.EventReminderScheduler
import ru.urfu.android.practice_semester_end.events.impl.domain.repository.EventsRepository
import ru.urfu.android.practice_semester_end.notes.api.NotesCleaner
import ru.urfu.android.practice_semester_end.notes.impl.data.local.NotePhotoStorage
import ru.urfu.android.practice_semester_end.notes.impl.data.local.NotesDatabase
import ru.urfu.android.practice_semester_end.notes.impl.data.repository.NotesRepositoryImpl
import ru.urfu.android.practice_semester_end.notes.impl.domain.repository.NotesRepository

val repositoryModule = module {
    single<EventsRepository> { EventsRepositoryImpl(get()) }
    single<EventsProvider> { EventsProviderImpl(get()) }
    single<EventReminderScheduler> { AlarmEventReminderScheduler(androidContext()) }

    single { NotesDatabase.build(androidContext()) }
    single { get<NotesDatabase>().notesDao() }
    single { NotePhotoStorage(androidContext()) }
    single { NotesRepositoryImpl(get(), get()) }
    single<NotesRepository> { get<NotesRepositoryImpl>() }
    single<NotesCleaner> { get<NotesRepositoryImpl>() }
}
