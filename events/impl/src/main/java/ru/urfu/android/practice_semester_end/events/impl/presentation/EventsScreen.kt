package ru.urfu.android.practice_semester_end.events.impl.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Text
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import org.koin.androidx.compose.koinViewModel
import ru.urfu.android.practice_semester_end.events.impl.domain.model.Event
import ru.urfu.android.practice_semester_end.events.impl.presentation.model.EventsError
import ru.urfu.android.practice_semester_end.events.impl.presentation.model.EventsViewState

@Composable
fun EventsScreen(
    viewModel: EventsViewModel = koinViewModel(),
) {
    val state by viewModel.viewState.collectAsStateWithLifecycle()

    EventsScreen(
        state = state,
        onRefresh = viewModel::refresh,
        onRefreshErrorShown = viewModel::onRefreshErrorShown,
    )
}

@Composable
fun EventsScreen(
    state: EventsViewState,
    onRefresh: () -> Unit = {},
    onRefreshErrorShown: () -> Unit = {},
) {
    val snackbarHostState = remember { SnackbarHostState() }

    val refreshError = (state as? EventsViewState.Content)?.refreshError
    LaunchedEffect(refreshError) {
        if (refreshError != null) {
            val result = snackbarHostState.showSnackbar(
                message = refreshError.message,
                actionLabel = "Повторить",
                duration = SnackbarDuration.Long,
            )
            onRefreshErrorShown()
            if (result == SnackbarResult.ActionPerformed) onRefresh()
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        ScreenTitle(title = "События")
        Box(modifier = Modifier.fillMaxSize()) {
            when (state) {
                EventsViewState.Loading -> LoadingState()
                is EventsViewState.Error -> ErrorState(error = state.error, onRetry = onRefresh)
                is EventsViewState.Content -> EventsContent(state = state, onRefresh = onRefresh)
            }
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.align(Alignment.BottomCenter),
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun EventsContent(
    state: EventsViewState.Content,
    onRefresh: () -> Unit,
) {
    PullToRefreshBox(
        isRefreshing = state.isRefreshing,
        onRefresh = onRefresh,
        modifier = Modifier.fillMaxSize(),
    ) {
        if (state.events.isEmpty()) {
            // Скролл нужен, чтобы pull-to-refresh работал и на пустом экране.
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Событий пока нет",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(top = 120.dp),
                )
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize()) {
                items(state.events, key = { it.id }) { event ->
                    EventListItem(event = event)
                }
            }
        }
    }
}

@Composable
private fun LoadingState() {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CircularProgressIndicator()
        Spacer(Modifier.height(16.dp))
        Text("Загружаем события…", style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun ErrorState(
    error: EventsError,
    onRetry: () -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Icon(
            imageVector = Icons.Default.Warning,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.error,
            modifier = Modifier.size(48.dp),
        )
        Spacer(Modifier.height(16.dp))
        Text(
            text = error.title,
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(8.dp))
        Text(
            text = error.message,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
        Spacer(Modifier.height(24.dp))
        Button(onClick = onRetry) {
            Icon(Icons.Default.Refresh, contentDescription = null)
            Text("Повторить", modifier = Modifier.padding(start = 8.dp))
        }
    }
}

@Composable
private fun ScreenTitle(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .windowInsetsPadding(WindowInsets.statusBars)
            .padding(horizontal = 16.dp, vertical = 8.dp),
    ) {
        Text(text = title, style = MaterialTheme.typography.titleLarge)
    }
}

@Preview(showBackground = true)
@Composable
private fun EventsScreenErrorPreview() {
    MaterialTheme {
        EventsScreen(state = EventsViewState.Error(EventsError.NoConnection))
    }
}

@Preview(showBackground = true)
@Composable
private fun EventsScreenContentPreview() {
    MaterialTheme {
        EventsScreen(
            state = EventsViewState.Content(
                listOf(Event(1, "Митап Kotlin-сообщества", "Серверный Kotlin")),
            ),
        )
    }
}
