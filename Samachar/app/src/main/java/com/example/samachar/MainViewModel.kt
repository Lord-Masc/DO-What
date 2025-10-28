package com.example.samachar.presentation

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.samachar.domain.manager.useCases.app_entry.AppEntryUseCases
import com.example.samachar.presentation.nav_graph.Route
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val appEntryUseCases: AppEntryUseCases
) : ViewModel() {

    var splashCondition by mutableStateOf(true)
        private set

    var startDestination by mutableStateOf(Route.AppStartNavigation.route)
        private set

    init {
        appEntryUseCases.readAppEntry()
            .onEach { shouldStartFromHomeScreen ->
                if (shouldStartFromHomeScreen) {
                        startDestination = Route.NewsNavigation.route
                    } else {
                        startDestination = Route.AppStartNavigation.route
                    }
                    delay(300) // simulate splash wait
                    splashCondition = false
                }.launchIn(viewModelScope)

    }
}
