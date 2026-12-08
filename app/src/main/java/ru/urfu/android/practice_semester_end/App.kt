package ru.urfu.android.practice_semester_end

import android.app.Application
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import ru.urfu.android.practice_semester_end.di.navigationModule
import ru.urfu.android.practice_semester_end.di.networkModule
import ru.urfu.android.practice_semester_end.di.repositoryModule
import ru.urfu.android.practice_semester_end.di.viewModelModule

class PracticeSemesterEndApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@PracticeSemesterEndApp)
            modules(navigationModule, networkModule, repositoryModule, viewModelModule)
        }
    }
}
