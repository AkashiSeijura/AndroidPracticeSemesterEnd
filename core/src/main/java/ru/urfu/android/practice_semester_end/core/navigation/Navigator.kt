package ru.urfu.android.practice_semester_end.core.navigation

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.snapshots.SnapshotStateList

class Navigator(startDestination: Route) {
    val backStack: SnapshotStateList<Route> = mutableStateListOf(startDestination)

    fun goTo(destination: Route) {
        backStack.add(destination)
    }

    fun goBack() {
        backStack.removeLastOrNull()
    }
}
